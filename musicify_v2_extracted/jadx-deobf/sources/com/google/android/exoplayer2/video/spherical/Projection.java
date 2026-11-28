package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Projection {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final Mesh leftMesh;
    public final Mesh rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    /* JADX INFO: compiled from: MusicApp */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Mesh {
        private final SubMesh[] subMeshes;

        public Mesh(SubMesh... subMeshArr) {
            this.subMeshes = subMeshArr;
        }

        public SubMesh getSubMesh(int i10) {
            return this.subMeshes[i10];
        }

        public int getSubMeshCount() {
            return this.subMeshes.length;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SubMesh {
        public static final int VIDEO_TEXTURE_ID = 0;
        public final int mode;
        public final float[] textureCoords;
        public final int textureId;
        public final float[] vertices;

        public SubMesh(int i10, float[] fArr, float[] fArr2, int i11) {
            this.textureId = i10;
            Assertions.checkArgument(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.vertices = fArr;
            this.textureCoords = fArr2;
            this.mode = i11;
        }

        public int getVertexCount() {
            return this.vertices.length / 3;
        }
    }

    public Projection(Mesh mesh, int i10) {
        this(mesh, mesh, i10);
    }

    public static Projection createEquirectangular(int i10) {
        return createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, i10);
    }

    public Projection(Mesh mesh, Mesh mesh2, int i10) {
        this.leftMesh = mesh;
        this.rightMesh = mesh2;
        this.stereoMode = i10;
        this.singleMesh = mesh == mesh2;
    }

    public static Projection createEquirectangular(float f10, int i10, int i11, float f11, float f12, int i12) {
        int i13 = i10;
        Assertions.checkArgument(f10 > 0.0f);
        Assertions.checkArgument(i13 >= 1);
        Assertions.checkArgument(i11 >= 1);
        Assertions.checkArgument(f11 > 0.0f && f11 <= 180.0f);
        Assertions.checkArgument(f12 > 0.0f && f12 <= 360.0f);
        float radians = (float) Math.toRadians(f11);
        float radians2 = (float) Math.toRadians(f12);
        float f13 = radians / i13;
        float f14 = radians2 / i11;
        int i14 = i11 + 1;
        int iM3196a = C1894b.m3196a(i14, 2, 2, i13);
        float[] fArr = new float[iM3196a * 3];
        float[] fArr2 = new float[iM3196a * 2];
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < i13) {
            float f15 = radians / 2.0f;
            float f16 = (i15 * f13) - f15;
            int i18 = i15 + 1;
            float f17 = (i18 * f13) - f15;
            int i19 = 0;
            while (i19 < i14) {
                float f18 = radians;
                float f19 = radians2;
                int i20 = 2;
                int i21 = 0;
                while (i21 < i20) {
                    float f20 = i21 == 0 ? f16 : f17;
                    float f21 = f13;
                    float f22 = i19 * f14;
                    float f23 = f14;
                    float f24 = f16;
                    double d10 = f10;
                    double d11 = (f22 + 3.1415927f) - (f19 / 2.0f);
                    double dSin = Math.sin(d11) * d10;
                    double d12 = f20;
                    fArr[i16] = -((float) (Math.cos(d12) * dSin));
                    fArr[i16 + 1] = (float) (Math.sin(d12) * d10);
                    int i22 = i16 + 3;
                    fArr[i16 + 2] = (float) (Math.cos(d11) * d10 * Math.cos(d12));
                    fArr2[i17] = f22 / f19;
                    int i23 = i17 + 2;
                    fArr2[i17 + 1] = ((i15 + i21) * f21) / f18;
                    if ((i19 == 0 && i21 == 0) || (i19 == i11 && i21 == 1)) {
                        System.arraycopy(fArr, i16, fArr, i22, 3);
                        i16 += 6;
                        i20 = 2;
                        System.arraycopy(fArr2, i17, fArr2, i23, 2);
                        i17 += 4;
                    } else {
                        i20 = 2;
                        i16 = i22;
                        i17 = i23;
                    }
                    i21++;
                    f13 = f21;
                    f14 = f23;
                    f16 = f24;
                }
                i19++;
                radians2 = f19;
                radians = f18;
            }
            i13 = i10;
            i15 = i18;
        }
        return new Projection(new Mesh(new SubMesh(0, fArr, fArr2, 1)), i12);
    }
}
