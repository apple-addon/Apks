package G4;

import C3.U;
import Z3.InterfaceC2808p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface K {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f4702b;

        public a(String str, byte[] bArr) {
            this.f4701a = str;
            this.f4702b = bArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<a> f4705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f4706d;

        public b(int i10, String str, int i11, ArrayList arrayList, byte[] bArr) {
            this.f4703a = str;
            this.f4704b = i11;
            this.f4705c = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
            this.f4706d = bArr;
        }

        public final int a() {
            int i10 = this.f4704b;
            if (i10 != 2) {
                return i10 != 3 ? 0 : 512;
            }
            return com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f4711e;

        public c(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        public final void a() {
            int i10 = this.f4710d;
            this.f4710d = i10 == Integer.MIN_VALUE ? this.f4708b : i10 + this.f4709c;
            this.f4711e = this.f4707a + this.f4710d;
        }

        public final void b() {
            if (this.f4710d == Integer.MIN_VALUE) {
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
            this.f4707a = str;
            this.f4708b = i11;
            this.f4709c = i12;
            this.f4710d = Integer.MIN_VALUE;
            this.f4711e = "";
        }
    }

    void a(U u9, InterfaceC2808p interfaceC2808p, c cVar);

    void b(int i10, C3.K k10) throws p509z3.B;

    void seek();
}
