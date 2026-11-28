package p920w0;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p118F9.C1364j;
import p292Nj.C4111l;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p984z0.C25512C0;

/* JADX INFO: renamed from: w0.W4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24022W4 {

    /* JADX INFO: renamed from: a */
    public final C8348c f80518a = C8349d.m10877a();

    /* JADX INFO: renamed from: b */
    public final C25512C0 f80519b = C0558f.m1093h(null);

    /* JADX INFO: renamed from: w0.W4$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC23960N4 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC24131k5 f80520a;

        /* JADX INFO: renamed from: b */
        public final C4111l f80521b;

        public a(InterfaceC24131k5 interfaceC24131k5, C4111l c4111l) {
            this.f80520a = interfaceC24131k5;
            this.f80521b = c4111l;
        }

        @Override // p920w0.InterfaceC23960N4
        /* JADX INFO: renamed from: a */
        public final InterfaceC24131k5 mo30309a() {
            return this.f80520a;
        }

        @Override // p920w0.InterfaceC23960N4
        /* JADX INFO: renamed from: b */
        public final void mo30310b() {
            C4111l c4111l = this.f80521b;
            if (c4111l.isActive()) {
                c4111l.resumeWith(EnumC24123j5.ActionPerformed);
            }
        }

        @Override // p920w0.InterfaceC23960N4
        public final void dismiss() {
            C4111l c4111l = this.f80521b;
            if (c4111l.isActive()) {
                c4111l.resumeWith(EnumC24123j5.Dismissed);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f80520a, aVar.f80520a) && this.f80521b.equals(aVar.f80521b);
        }

        public final int hashCode() {
            return this.f80521b.hashCode() + (this.f80520a.hashCode() * 31);
        }
    }

    /* JADX INFO: renamed from: w0.W4$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC24131k5 {

        /* JADX INFO: renamed from: a */
        public final String f80522a;

        /* JADX INFO: renamed from: b */
        public final EnumC23967O4 f80523b;

        public b(String str, EnumC23967O4 enumC23967O4) {
            this.f80522a = str;
            this.f80523b = enumC23967O4;
        }

        @Override // p920w0.InterfaceC24131k5
        /* JADX INFO: renamed from: a */
        public final String mo30352a() {
            return null;
        }

        @Override // p920w0.InterfaceC24131k5
        /* JADX INFO: renamed from: b */
        public final boolean mo30353b() {
            return false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f80522a.equals(bVar.f80522a) && this.f80523b == bVar.f80523b;
        }

        @Override // p920w0.InterfaceC24131k5
        public final EnumC23967O4 getDuration() {
            return this.f80523b;
        }

        @Override // p920w0.InterfaceC24131k5
        public final String getMessage() {
            return this.f80522a;
        }

        public final int hashCode() {
            return this.f80523b.hashCode() + C1364j.m2296b(this.f80522a.hashCode() * 961, 31, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
    
        if (r9 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [w0.W4] */
    /* JADX WARN: Type inference failed for: r7v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r7v4, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m30351a(b bVar, Continuation continuation) throws Throwable {
        C24029X4 c24029x4;
        InterfaceC24131k5 interfaceC24131k5;
        InterfaceC8346a interfaceC8346a;
        if (continuation instanceof C24029X4) {
            c24029x4 = (C24029X4) continuation;
            int i10 = c24029x4.f80556e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24029x4.f80556e = i10 - Integer.MIN_VALUE;
            } else {
                c24029x4 = new C24029X4(this, continuation);
            }
        } else {
            c24029x4 = new C24029X4(this, continuation);
        }
        Object objM6244r = c24029x4.f80554c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24029x4.f80556e;
        C25512C0 c25512c0 = this.f80519b;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(objM6244r);
                    c24029x4.f80552a = bVar;
                    C8348c c8348c = this.f80518a;
                    c24029x4.f80553b = c8348c;
                    c24029x4.f80556e = 1;
                    Object objMo10873a = c8348c.mo10873a(c24029x4);
                    interfaceC8346a = c8348c;
                    interfaceC24131k5 = bVar;
                    if (objMo10873a != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i11 == 1) {
                    InterfaceC8346a interfaceC8346a2 = c24029x4.f80553b;
                    InterfaceC24131k5 interfaceC24131k6 = c24029x4.f80552a;
                    C8541r.m11034b(objM6244r);
                    interfaceC8346a = interfaceC8346a2;
                    interfaceC24131k5 = interfaceC24131k6;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC8346a interfaceC8346a3 = c24029x4.f80553b;
                    C8541r.m11034b(objM6244r);
                    this = interfaceC8346a3;
                }
                c25512c0.setValue(null);
                this.mo10874b(null);
                return objM6244r;
                c24029x4.f80552a = interfaceC24131k5;
                c24029x4.f80553b = interfaceC8346a;
                c24029x4.f80556e = 2;
                C4111l c4111l = new C4111l(1, C12957W.m16698c(c24029x4));
                c4111l.m6245s();
                c25512c0.setValue(new a(interfaceC24131k5, c4111l));
                objM6244r = c4111l.m6244r();
                this = interfaceC8346a;
            } catch (Throwable th2) {
                c25512c0.setValue(null);
                throw th2;
            }
        } catch (Throwable th3) {
            this.mo10874b(null);
            throw th3;
        }
    }
}
