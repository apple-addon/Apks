package S3;

import F3.m;
import L3.f;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f19113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f19114k;

    @Override // V3.j.d
    public final void cancelLoad() {
        this.f19114k = true;
    }

    @Override // V3.j.d
    public final void load() throws IOException {
        try {
            this.f19112i.b(this.f19105b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f19114k) {
                byte[] bArr = this.f19113j;
                if (bArr.length < i11 + C.ROLE_FLAG_HAS_CHAPTER_TRACK) {
                    this.f19113j = Arrays.copyOf(bArr, bArr.length + C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                }
                i10 = this.f19112i.read(this.f19113j, i11, C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f19114k) {
                ((f.a) this).l = Arrays.copyOf(this.f19113j, i11);
            }
        } finally {
            m.z(this.f19112i);
        }
    }
}
