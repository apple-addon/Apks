package X9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements android.view.animation.Interpolator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f26098c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f26099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26100b;

    static {
            r0 = 97
            float[] r0 = new float[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [0, 973279855, 990057071, 998445679, 1004888130, 1008981770, 1013061989, 1017370378, 1020591604, 1023611503, 1025490551, 1027906470, 1030590824, 1032939635, 1034952901, 1037100384, 1039382086, 1040858481, 1042066440, 1043341509, 1044817904, 1046227190, 1047502258, 1048810881, 1049549079, 1050220167, 1050924810, 1051595899, 1052199879, 1052703195, 1053240066, 1053743383, 1054213145, 1054615798, 1054951342, 1055286886, 1055555322, 1055823757, 1056058638, 1056259965, 1056394183, 1056545178, 1056662618, 1056763281, 1056830390, 1056897499, 1056931054, 1056947831, 1056964608, 1056972997, 1056998162, 1057031717, 1057082049, 1057132380, 1057196134, 1057300152, 1057400816, 1057501479, 1057618919, 1057769914, 1057937687, 1058155790, 1058407449, 1058675884, 1058961097, 1059229532, 1059531522, 1059850289, 1060219388, 1060571709, 1060890477, 1061276353, 1061645451, 1061980996, 1062333317, 1062668861, 1062970851, 1063222510, 1063490945, 1063742603, 1063977484, 1064178811, 1064346583, 1064514355, 1064648573, 1064782791, 1064900231, 1065000894, 1065068003, 1065143501, 1065202221, 1065252553, 1065286107, 1065319662, 1065336439, 1065344827, 1065353216} // fill-array
            X9.a.f26098c = r0
            return
    }

    public a() {
            r2 = this;
            float[] r0 = X9.a.f26098c
            r2.<init>()
            r2.f26099a = r0
            int r0 = r0.length
            int r0 = r0 + (-1)
            float r0 = (float) r0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 / r0
            r2.f26100b = r1
            return
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r4) {
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 < 0) goto L7
            return r0
        L7:
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 > 0) goto Ld
            return r0
        Ld:
            float[] r0 = r3.f26099a
            int r1 = r0.length
            int r1 = r1 + (-1)
            float r1 = (float) r1
            float r1 = r1 * r4
            int r1 = (int) r1
            int r2 = r0.length
            int r2 = r2 + (-2)
            int r1 = java.lang.Math.min(r1, r2)
            float r2 = (float) r1
            float r3 = r3.f26100b
            float r2 = r2 * r3
            float r4 = r4 - r2
            float r4 = r4 / r3
            r3 = r0[r1]
            int r1 = r1 + 1
            r0 = r0[r1]
            float r3 = I6.P.a(r0, r3, r4, r3)
            return r3
    }
}
