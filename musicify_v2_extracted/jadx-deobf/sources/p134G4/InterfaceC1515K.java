package p134G4;

import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p047C3.C0497K;
import p047C3.C0506U;
import p521Z3.InterfaceC8202p;
import p987z3.C25701B;

/* JADX INFO: renamed from: G4.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1515K {

    /* JADX INFO: renamed from: G4.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f4723a;

        /* JADX INFO: renamed from: b */
        public final byte[] f4724b;

        public a(String str, byte[] bArr) {
            this.f4723a = str;
            this.f4724b = bArr;
        }
    }

    /* JADX INFO: renamed from: G4.K$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f4725a;

        /* JADX INFO: renamed from: b */
        public final int f4726b;

        /* JADX INFO: renamed from: c */
        public final List<a> f4727c;

        /* JADX INFO: renamed from: d */
        public final byte[] f4728d;

        public b(int i10, String str, int i11, ArrayList arrayList, byte[] bArr) {
            this.f4725a = str;
            this.f4726b = i11;
            this.f4727c = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
            this.f4728d = bArr;
        }

        /* JADX INFO: renamed from: a */
        public final int m2610a() {
            int i10 = this.f4726b;
            if (i10 != 2) {
                return i10 != 3 ? 0 : 512;
            }
            return C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        }
    }

    /* JADX INFO: renamed from: G4.K$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f4729a;

        /* JADX INFO: renamed from: b */
        public final int f4730b;

        /* JADX INFO: renamed from: c */
        public final int f4731c;

        /* JADX INFO: renamed from: d */
        public int f4732d;

        /* JADX INFO: renamed from: e */
        public String f4733e;

        public c(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        /* JADX INFO: renamed from: a */
        public final void m2611a() {
            int i10 = this.f4732d;
            this.f4732d = i10 == Integer.MIN_VALUE ? this.f4730b : i10 + this.f4731c;
            this.f4733e = this.f4729a + this.f4732d;
        }

        /* JADX INFO: renamed from: b */
        public final void m2612b() {
            if (this.f4732d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public c(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f4729a = str;
            this.f4730b = i11;
            this.f4731c = i12;
            this.f4732d = Integer.MIN_VALUE;
            this.f4733e = "";
        }
    }

    /* JADX INFO: renamed from: a */
    void mo2602a(C0506U c0506u, InterfaceC8202p interfaceC8202p, c cVar);

    /* JADX INFO: renamed from: b */
    void mo2603b(int i10, C0497K c0497k) throws C25701B;

    void seek();
}
