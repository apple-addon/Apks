package p301ob;

import Nj.C1699g;
import Nj.H;
import Nj.Y;
import Zj.c;
import Zj.d;
import com.apple.android.music.foothill.javanative.FPDIInterface;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.foothill.impl.b f67245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f67246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f67247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FPDIInterface.FPDIContextRef f67248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EnumC0789b f67249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Exception f67250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f67251g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Basic;
        public static final a Basic_Prime;
        public static final a Full;

        static {
            a aVar = new a("Basic", 0);
            Basic = aVar;
            a aVar2 = new a("Full", 1);
            Full = aVar2;
            a aVar3 = new a("Basic_Prime", 2);
            Basic_Prime = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ob.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0789b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0789b[] $VALUES;
        public static final EnumC0789b Established;
        public static final EnumC0789b Invalid;

        static {
            EnumC0789b enumC0789b = new EnumC0789b("Invalid", 0);
            Invalid = enumC0789b;
            EnumC0789b enumC0789b2 = new EnumC0789b("Established", 1);
            Established = enumC0789b2;
            EnumC0789b[] enumC0789bArr = {enumC0789b, enumC0789b2};
            $VALUES = enumC0789bArr;
            $ENTRIES = C4609h0.e(enumC0789bArr);
        }

        public EnumC0789b() {
            throw null;
        }

        public static EnumC0789b valueOf(String str) {
            return (EnumC0789b) Enum.valueOf(EnumC0789b.class, str);
        }

        public static EnumC0789b[] values() {
            return (EnumC0789b[]) $VALUES.clone();
        }
    }

    public b(com.apple.android.music.foothill.impl.b bVar, a sessionType) {
        l.g(sessionType, "sessionType");
        this.f67245a = bVar;
        this.f67246b = sessionType;
        this.f67247c = b.class.getSimpleName();
        this.f67249e = EnumC0789b.Invalid;
        this.f67251g = d.a();
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new p301ob.a(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x015c, code lost:
    
        if (r15 == r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ob.b.a r14, p150gi.c r15) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p301ob.b.a(ob.b$a, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[Catch: Exception -> 0x008c, all -> 0x0093, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:31:0x0078, B:32:0x0081, B:34:0x0085), top: B:52:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final Serializable b(byte[] bArr, p150gi.c cVar) throws Throwable {
        d dVar;
        Zj.a aVar;
        b bVar;
        Zj.a aVar2;
        ?? A2;
        FPDIInterface.FPDIContextRef fPDIContextRef;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f67262f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f67262f = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object obj = dVar.f67260d;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f67262f;
        try {
            try {
                try {
                    if (i11 == 0) {
                        r.b(obj);
                        dVar.f67257a = this;
                        dVar.f67258b = bArr;
                        aVar = this.f67251g;
                        dVar.f67259c = aVar;
                        dVar.f67262f = 1;
                        if (aVar.a(dVar) != aVar3) {
                        }
                        return aVar3;
                    }
                    if (i11 == 1) {
                        Zj.a aVar4 = dVar.f67259c;
                        bArr = dVar.f67258b;
                        b bVar2 = dVar.f67257a;
                        r.b(obj);
                        aVar = aVar4;
                        this = bVar2;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar2 = dVar.f67259c;
                        bArr = dVar.f67258b;
                        bVar = dVar.f67257a;
                        try {
                            r.b(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            aVar2.b(null);
                            throw th;
                        }
                    }
                    aVar = aVar2;
                    this = bVar;
                    this.getClass();
                    int length = bArr.length;
                    Objects.toString(this.f67246b);
                    fPDIContextRef = this.f67248d;
                    if (fPDIContextRef != null) {
                        A2 = this.f67245a.a(fPDIContextRef, bArr);
                    } else {
                        A2 = 0;
                    }
                    aVar.b(null);
                    return A2;
                    fPDIContextRef = this.f67248d;
                    if (fPDIContextRef != null) {
                        A2 = this.f67245a.a(fPDIContextRef, bArr);
                    } else {
                        A2 = 0;
                    }
                } catch (Exception unused) {
                }
                this.getClass();
                int length2 = bArr.length;
                Objects.toString(this.f67246b);
                aVar.b(null);
                return A2;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                aVar2 = aVar;
                aVar2.b(null);
                throw th;
            }
            if (this.f67249e != EnumC0789b.Established) {
                try {
                    a aVar5 = this.f67246b;
                    dVar.f67257a = this;
                    dVar.f67258b = bArr;
                    dVar.f67259c = aVar;
                    dVar.f67262f = 2;
                    if (this.a(aVar5, dVar) != aVar3) {
                        bVar = this;
                        aVar2 = aVar;
                        aVar = aVar2;
                        this = bVar;
                    }
                    return aVar3;
                } catch (Throwable th4) {
                    th = th4;
                    aVar2 = aVar;
                    aVar2.b(null);
                    throw th;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            th = th;
            aVar2 = aVar;
            aVar2.b(null);
            throw th;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        try {
            FPDIInterface.FPDIContextRef fPDIContextRef = this.f67248d;
            if (fPDIContextRef != null) {
                H1.a.n(FPDIInterface.f43123a.FPDIDestroy(fPDIContextRef));
            }
        } catch (R8.b e10) {
            e10.getMessage();
            e10.f16958a.name();
            FirebaseCrashlytics.getInstance().recordException(e10);
        } finally {
            this.f67248d = null;
            this.f67249e = EnumC0789b.Invalid;
        }
    }
}
