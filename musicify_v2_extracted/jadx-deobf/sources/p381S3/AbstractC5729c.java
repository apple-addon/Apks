package p381S3;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.Arrays;
import p112F3.C1255m;
import p237L3.C3447f;

/* JADX INFO: renamed from: S3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5729c extends AbstractC5728b {

    /* JADX INFO: renamed from: j */
    public byte[] f19358j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f19359k;

    @Override // p441V3.C7036j.d
    public final void cancelLoad() {
        this.f19359k = true;
    }

    @Override // p441V3.C7036j.d
    public final void load() throws IOException {
        try {
            this.f19357i.mo2166b(this.f19350b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f19359k) {
                byte[] bArr = this.f19358j;
                if (bArr.length < i11 + C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) {
                    this.f19358j = Arrays.copyOf(bArr, bArr.length + C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                }
                i10 = this.f19357i.read(this.f19358j, i11, C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f19359k) {
                ((C3447f.a) this).f11540l = Arrays.copyOf(this.f19358j, i11);
            }
        } finally {
            C1255m.m2212z(this.f19357i);
        }
    }
}
