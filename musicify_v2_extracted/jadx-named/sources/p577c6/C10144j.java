package p577c6;

import ai.C8541r;
import ai.C8543t;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2495e;
import p234L0.C3408a;
import p292Nj.C4111l;
import p523Z5.C8228o;
import p523Z5.C8230q;
import p523Z5.C8233t;
import p523Z5.EnumC8219f;
import p545a6.C8427f;
import p545a6.InterfaceC8422a;
import p667h6.C18877c;
import p667h6.C18878d;
import p667h6.C18879e;
import p688i6.C19106k;
import p688i6.EnumC19097b;
import p721jk.AbstractC19577F;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19583d;
import p721jk.C19599t;
import p721jk.C19602w;
import p721jk.InterfaceC19584e;
import p775n6.C20758g;
import p775n6.C20759h;
import p783nk.C20913e;
import p939wk.AbstractC24748l;
import p939wk.C24727B;
import p939wk.C24728C;
import p939wk.C24758v;
import p939wk.C24762z;

/* JADX INFO: renamed from: c6.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10144j implements InterfaceC10142h {

    /* JADX INFO: renamed from: f */
    public static final C19583d f37146f;

    /* JADX INFO: renamed from: g */
    public static final C19583d f37147g;

    /* JADX INFO: renamed from: a */
    public final String f37148a;

    /* JADX INFO: renamed from: b */
    public final C19106k f37149b;

    /* JADX INFO: renamed from: c */
    public final C8543t f37150c;

    /* JADX INFO: renamed from: d */
    public final C8543t f37151d;

    /* JADX INFO: renamed from: e */
    public final boolean f37152e;

    /* JADX INFO: renamed from: c6.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10142h.a<Uri> {

        /* JADX INFO: renamed from: a */
        public final C8543t f37153a;

        /* JADX INFO: renamed from: b */
        public final C8543t f37154b;

        /* JADX INFO: renamed from: c */
        public final boolean f37155c;

        public a(C8543t c8543t, C8543t c8543t2, boolean z10) {
            this.f37153a = c8543t;
            this.f37154b = c8543t2;
            this.f37155c = z10;
        }

        @Override // p577c6.InterfaceC10142h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10142h mo14673a(Object obj, C19106k c19106k) {
            Uri uri = (Uri) obj;
            if (C19981l.m26521c(uri.getScheme(), "http") || C19981l.m26521c(uri.getScheme(), "https")) {
                return new C10144j(uri.toString(), c19106k, this.f37153a, this.f37154b, this.f37155c);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: c6.j$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "coil.fetch.HttpUriFetcher", m24904f = "HttpUriFetcher.kt", m24905l = {77, 106}, m24906m = "fetch")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C10144j f37156a;

        /* JADX INFO: renamed from: b */
        public InterfaceC8422a.b f37157b;

        /* JADX INFO: renamed from: c */
        public Object f37158c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f37159d;

        /* JADX INFO: renamed from: f */
        public int f37161f;

        public b(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f37159d = obj;
            this.f37161f |= Integer.MIN_VALUE;
            return C10144j.this.mo14672a(this);
        }
    }

    static {
        C19583d.a aVar = new C19583d.a();
        aVar.f62966a = true;
        aVar.f62967b = true;
        f37146f = aVar.m25993a();
        C19583d.a aVar2 = new C19583d.a();
        aVar2.f62966a = true;
        aVar2.f62969d = true;
        f37147g = aVar2.m25993a();
    }

    public C10144j(String str, C19106k c19106k, C8543t c8543t, C8543t c8543t2, boolean z10) {
        this.f37148a = str;
        this.f37149b = c19106k;
        this.f37150c = c8543t;
        this.f37151d = c8543t2;
        this.f37152e = z10;
    }

    /* JADX INFO: renamed from: d */
    public static String m14674d(String str, C19602w c19602w) {
        String strM27350b;
        String str2 = c19602w != null ? c19602w.f63067a : null;
        if ((str2 == null || C1732w.m2973E(str2, AppleHeaderName.ContentTypePlainText, false)) && (strM27350b = C20758g.m27350b(MimeTypeMap.getSingleton(), str)) != null) {
            return strM27350b;
        }
        if (str2 != null) {
            return C1708A.m2877h0(str2, ';');
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ad A[Catch: Exception -> 0x01db, TryCatch #1 {Exception -> 0x01db, blocks: (B:85:0x01a7, B:87:0x01ad, B:89:0x01d2, B:91:0x01d7, B:90:0x01d5, B:95:0x01e0, B:96:0x01e5), top: B:110:0x01a7 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d2 A[Catch: Exception -> 0x01db, TryCatch #1 {Exception -> 0x01db, blocks: (B:85:0x01a7, B:87:0x01ad, B:89:0x01d2, B:91:0x01d7, B:90:0x01d5, B:95:0x01e0, B:96:0x01e5), top: B:110:0x01a7 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01d5 A[Catch: Exception -> 0x01db, TryCatch #1 {Exception -> 0x01db, blocks: (B:85:0x01a7, B:87:0x01ad, B:89:0x01d2, B:91:0x01d7, B:90:0x01d5, B:95:0x01e0, B:96:0x01e5), top: B:110:0x01a7 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e0 A[Catch: Exception -> 0x01db, TryCatch #1 {Exception -> 0x01db, blocks: (B:85:0x01a7, B:87:0x01ad, B:89:0x01d2, B:91:0x01d7, B:90:0x01d5, B:95:0x01e0, B:96:0x01e5), top: B:110:0x01a7 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v19, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v14 */
    @Override // p577c6.InterfaceC10142h
    /* JADX INFO: renamed from: a */
    public final Object mo14672a(Continuation<? super AbstractC10141g> continuation) throws Exception {
        b bVar;
        InterfaceC8422a.b bVarMo10932b;
        C18878d c18878dM25110a;
        Object objM14675b;
        C18877c c18877c;
        InterfaceC8422a interfaceC8422a;
        InterfaceC8422a.b bVar2;
        C19575D c19575d;
        C10144j c10144j;
        C19575D c19575d2;
        AbstractC19577F abstractC19577F;
        EnumC8219f enumC8219f;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f37161f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f37161f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b((AbstractC18775c) continuation);
            }
        } else {
            bVar = new b((AbstractC18775c) continuation);
        }
        Object obj = bVar.f37159d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = bVar.f37161f;
        try {
            if (r10 == 0) {
                C8541r.m11034b(obj);
                C19106k c19106k = this.f37149b;
                boolean zM25305a = c19106k.f61216n.m25305a();
                String str = this.f37148a;
                if (!zM25305a || (interfaceC8422a = (InterfaceC8422a) this.f37151d.getValue()) == null) {
                    bVarMo10932b = null;
                } else {
                    String str2 = c19106k.f61211i;
                    if (str2 == null) {
                        str2 = str;
                    }
                    bVarMo10932b = interfaceC8422a.mo10932b(str2);
                }
                if (bVarMo10932b != null) {
                    Long l = m14676c().m30829e(bVarMo10932b.getMetadata()).f84274d;
                    if (l != null && l.longValue() == 0) {
                        return new C10147m(m14679g(bVarMo10932b), m14674d(str, null), EnumC8219f.DISK);
                    }
                    if (!this.f37152e) {
                        C8228o c8228oM14679g = m14679g(bVarMo10932b);
                        C18877c c18877cM14678f = m14678f(bVarMo10932b);
                        return new C10147m(c8228oM14679g, m14674d(str, c18877cM14678f != null ? (C19602w) c18877cM14678f.f60620b.getValue() : null), EnumC8219f.DISK);
                    }
                    c18878dM25110a = new C18878d.b(m14677e(), m14678f(bVarMo10932b)).m25110a();
                    if (c18878dM25110a.f60625a == null && (c18877c = c18878dM25110a.f60626b) != null) {
                        return new C10147m(m14679g(bVarMo10932b), m14674d(str, (C19602w) c18877c.f60620b.getValue()), EnumC8219f.DISK);
                    }
                } else {
                    c18878dM25110a = new C18878d.b(m14677e(), null).m25110a();
                }
                C19572A c19572a = c18878dM25110a.f60625a;
                C19981l.m26522d(c19572a);
                bVar.f37156a = this;
                bVar.f37157b = bVarMo10932b;
                bVar.f37158c = c18878dM25110a;
                bVar.f37161f = 1;
                objM14675b = m14675b(c19572a, bVar);
                if (objM14675b == enumC18475a) {
                }
                return enumC18475a;
            }
            if (r10 != 1) {
                if (r10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19575d = (C19575D) bVar.f37158c;
                bVar2 = bVar.f37157b;
                c10144j = bVar.f37156a;
                try {
                    C8541r.m11034b(obj);
                    c19575d2 = (C19575D) obj;
                    try {
                        Bitmap.Config[] configArr = C20758g.f67397a;
                        abstractC19577F = c19575d2.f62888g;
                        if (abstractC19577F != null) {
                            throw new IllegalStateException("response body == null");
                        }
                        c10144j.getClass();
                        C8233t c8233t = new C8233t(abstractC19577F.mo394h(), new C8230q(c10144j.f37149b.f61203a), null);
                        String strM14674d = m14674d(c10144j.f37148a, abstractC19577F.mo393c());
                        if (c19575d2.f62889h != null) {
                            enumC8219f = EnumC8219f.NETWORK;
                        } else {
                            enumC8219f = EnumC8219f.DISK;
                        }
                        return new C10147m(c8233t, strM14674d, enumC8219f);
                    } catch (Exception e10) {
                        e = e10;
                        c19575d = c19575d2;
                        try {
                            C20758g.m27349a(c19575d);
                            throw e;
                        } catch (Exception e11) {
                            e = e11;
                            r10 = bVar2;
                            if (r10 != 0) {
                                C20758g.m27349a(r10);
                            }
                            throw e;
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    C20758g.m27349a(c19575d);
                    throw e;
                }
            }
            C18878d c18878d = (C18878d) bVar.f37158c;
            bVarMo10932b = bVar.f37157b;
            C10144j c10144j2 = bVar.f37156a;
            C8541r.m11034b(obj);
            c18878dM25110a = c18878d;
            this = c10144j2;
            objM14675b = obj;
            C19575D c19575d3 = (C19575D) objM14675b;
            Bitmap.Config[] configArr2 = C20758g.f67397a;
            AbstractC19577F abstractC19577F2 = c19575d3.f62888g;
            if (abstractC19577F2 == null) {
                throw new IllegalStateException("response body == null");
            }
            try {
                InterfaceC8422a.b bVarM14680h = this.m14680h(bVarMo10932b, c18878dM25110a.f60625a, c19575d3, c18878dM25110a.f60626b);
                String str3 = this.f37148a;
                try {
                    if (bVarM14680h != null) {
                        C8228o c8228oM14679g2 = this.m14679g(bVarM14680h);
                        C18877c c18877cM14678f2 = this.m14678f(bVarM14680h);
                        return new C10147m(c8228oM14679g2, m14674d(str3, c18877cM14678f2 != null ? (C19602w) c18877cM14678f2.f60620b.getValue() : null), EnumC8219f.NETWORK);
                    }
                    if (abstractC19577F2.mo392b() > 0) {
                        return new C10147m(new C8233t(abstractC19577F2.mo394h(), new C8230q(this.f37149b.f61203a), null), m14674d(str3, abstractC19577F2.mo393c()), c19575d3.f62889h != null ? EnumC8219f.NETWORK : EnumC8219f.DISK);
                    }
                    C20758g.m27349a(c19575d3);
                    C19572A c19572aM14677e = this.m14677e();
                    bVar.f37156a = this;
                    bVar.f37157b = bVarM14680h;
                    bVar.f37158c = c19575d3;
                    bVar.f37161f = 2;
                    Object objM14675b2 = this.m14675b(c19572aM14677e, bVar);
                    if (objM14675b2 != enumC18475a) {
                        bVar2 = bVarM14680h;
                        obj = objM14675b2;
                        c10144j = this;
                        c19575d = c19575d3;
                        c19575d2 = (C19575D) obj;
                        Bitmap.Config[] configArr3 = C20758g.f67397a;
                        abstractC19577F = c19575d2.f62888g;
                        if (abstractC19577F != null) {
                            throw new IllegalStateException("response body == null");
                        }
                        c10144j.getClass();
                        C8233t c8233t2 = new C8233t(abstractC19577F.mo394h(), new C8230q(c10144j.f37149b.f61203a), null);
                        String strM14674d2 = m14674d(c10144j.f37148a, abstractC19577F.mo393c());
                        if (c19575d2.f62889h != null) {
                            enumC8219f = EnumC8219f.NETWORK;
                        } else {
                            enumC8219f = EnumC8219f.DISK;
                        }
                        return new C10147m(c8233t2, strM14674d2, enumC8219f);
                    }
                    return enumC18475a;
                } catch (Exception e13) {
                    bVar2 = bVarM14680h;
                    e = e13;
                    c19575d = c19575d3;
                    C20758g.m27349a(c19575d);
                    throw e;
                }
            } catch (Exception e14) {
                e = e14;
                bVar2 = bVarMo10932b;
            }
        } catch (Exception e15) {
            e = e15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m14675b(C19572A c19572a, AbstractC18775c abstractC18775c) throws Throwable {
        C10145k c10145k;
        C19575D c19575dMo25995d;
        int i10;
        if (abstractC18775c instanceof C10145k) {
            c10145k = (C10145k) abstractC18775c;
            int i11 = c10145k.f37164c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10145k.f37164c = i11 - Integer.MIN_VALUE;
            } else {
                c10145k = new C10145k(this, abstractC18775c);
            }
        } else {
            c10145k = new C10145k(this, abstractC18775c);
        }
        Object objM6244r = c10145k.f37162a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c10145k.f37164c;
        if (i12 == 0) {
            C8541r.m11034b(objM6244r);
            Bitmap.Config[] configArr = C20758g.f67397a;
            boolean zM26521c = C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper());
            C8543t c8543t = this.f37150c;
            if (!zM26521c) {
                C20913e c20913eMo25998a = ((InterfaceC19584e.a) c8543t.getValue()).mo25998a(c19572a);
                c10145k.f37164c = 1;
                C4111l c4111l = new C4111l(1, C12957W.m16698c(c10145k));
                c4111l.m6245s();
                C20759h c20759h = new C20759h(c20913eMo25998a, c4111l);
                c20913eMo25998a.mo25997z0(c20759h);
                c4111l.m6247u(c20759h);
                objM6244r = c4111l.m6244r();
                if (objM6244r == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (this.f37149b.f61217o.m25305a()) {
                    throw new NetworkOnMainThreadException();
                }
                c19575dMo25995d = ((InterfaceC19584e.a) c8543t.getValue()).mo25998a(c19572a).mo25995d();
            }
            if (!c19575dMo25995d.m25975c() || (i10 = c19575dMo25995d.f62885d) == 304) {
                return c19575dMo25995d;
            }
            AbstractC19577F abstractC19577F = c19575dMo25995d.f62888g;
            if (abstractC19577F != null) {
                C20758g.m27349a(abstractC19577F);
            }
            StringBuilder sbM3981c = C2495e.m3981c(i10, "HTTP ", ": ");
            sbM3981c.append(c19575dMo25995d.f62884c);
            throw new C18879e(sbM3981c.toString());
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objM6244r);
        c19575dMo25995d = (C19575D) objM6244r;
        if (c19575dMo25995d.m25975c()) {
        }
        return c19575dMo25995d;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC24748l m14676c() {
        Object value = this.f37151d.getValue();
        C19981l.m26522d(value);
        return ((InterfaceC8422a) value).mo10933c();
    }

    /* JADX INFO: renamed from: e */
    public final C19572A m14677e() {
        C19572A.a aVar = new C19572A.a();
        aVar.m25970h(this.f37148a);
        C19106k c19106k = this.f37149b;
        aVar.m25967e(c19106k.f61212j);
        for (Map.Entry<Class<?>, Object> entry : c19106k.f61213k.f61233a.entrySet()) {
            Class<?> key = entry.getKey();
            C19981l.m26523e(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            aVar.m25969g(key, entry.getValue());
        }
        EnumC19097b enumC19097b = c19106k.f61216n;
        boolean zM25305a = enumC19097b.m25305a();
        boolean zM25305a2 = c19106k.f61217o.m25305a();
        if (!zM25305a2 && zM25305a) {
            aVar.m25965c(C19583d.f62952o);
        } else if (!zM25305a2 || zM25305a) {
            if (!zM25305a2 && !zM25305a) {
                aVar.m25965c(f37147g);
            }
        } else if (enumC19097b.m25306e()) {
            aVar.m25965c(C19583d.f62951n);
        } else {
            aVar.m25965c(f37146f);
        }
        return aVar.m25964b();
    }

    /* JADX INFO: renamed from: f */
    public final C18877c m14678f(InterfaceC8422a.b bVar) throws Throwable {
        Throwable th2;
        C18877c c18877c;
        try {
            C24728C c24728cM30835b = C24758v.m30835b(m14676c().mo10957i(bVar.getMetadata()));
            try {
                c18877c = new C18877c(c24728cM30835b);
                try {
                    c24728cM30835b.close();
                    th2 = null;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                try {
                    c24728cM30835b.close();
                } catch (Throwable th5) {
                    C3408a.m5302g(th4, th5);
                }
                th2 = th4;
                c18877c = null;
            }
            if (th2 != null) {
                throw th2;
            }
            C19981l.m26522d(c18877c);
            return c18877c;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final C8228o m14679g(InterfaceC8422a.b bVar) {
        C24762z data = bVar.getData();
        AbstractC24748l abstractC24748lM14676c = m14676c();
        String str = this.f37149b.f61211i;
        if (str == null) {
            str = this.f37148a;
        }
        return new C8228o(data, abstractC24748lM14676c, str, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0128  */
    /* JADX INFO: renamed from: h */
    public final InterfaceC8422a.b m14680h(InterfaceC8422a.b bVar, C19572A c19572a, C19575D c19575d, C18877c c18877c) {
        C8427f.a aVarMo10931a;
        Throwable th2;
        Unit unit;
        Long lValueOf;
        Unit unit2;
        C19106k c19106k = this.f37149b;
        Throwable th3 = null;
        if (c19106k.f61216n.m25306e()) {
            boolean z10 = this.f37152e;
            C19599t c19599t = c19575d.f62887f;
            if (!z10 || (!c19572a.m25961a().f62954b && !c19575d.m25974a().f62954b && !C19981l.m26521c(c19599t.m26022d("Vary"), "*"))) {
                if (bVar != null) {
                    aVarMo10931a = bVar.mo10935r0();
                } else {
                    InterfaceC8422a interfaceC8422a = (InterfaceC8422a) this.f37151d.getValue();
                    if (interfaceC8422a != null) {
                        String str = c19106k.f61211i;
                        if (str == null) {
                            str = this.f37148a;
                        }
                        aVarMo10931a = interfaceC8422a.mo10931a(str);
                    } else {
                        aVarMo10931a = null;
                    }
                }
                try {
                    if (aVarMo10931a != null) {
                        try {
                            if (c19575d.f62885d != 304 || c18877c == null) {
                                C24727B c24727bM30834a = C24758v.m30834a(m14676c().mo10956h(aVarMo10931a.m10961b()));
                                try {
                                    new C18877c(c19575d).m25107a(c24727bM30834a);
                                    unit = Unit.f64582a;
                                    try {
                                        c24727bM30834a.close();
                                        th2 = null;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                    }
                                } catch (Throwable th5) {
                                    try {
                                        c24727bM30834a.close();
                                    } catch (Throwable th6) {
                                        C3408a.m5302g(th5, th6);
                                    }
                                    th2 = th5;
                                    unit = null;
                                }
                                if (th2 != null) {
                                    throw th2;
                                }
                                C19981l.m26522d(unit);
                                C24727B c24727bM30834a2 = C24758v.m30834a(m14676c().mo10956h(aVarMo10931a.f29230a.m10950b(1)));
                                try {
                                    AbstractC19577F abstractC19577F = c19575d.f62888g;
                                    C19981l.m26522d(abstractC19577F);
                                    lValueOf = Long.valueOf(abstractC19577F.mo394h().mo30730T(c24727bM30834a2));
                                    try {
                                        c24727bM30834a2.close();
                                    } catch (Throwable th7) {
                                        th3 = th7;
                                    }
                                } catch (Throwable th8) {
                                    try {
                                        c24727bM30834a2.close();
                                    } catch (Throwable th9) {
                                        C3408a.m5302g(th8, th9);
                                    }
                                    th3 = th8;
                                    lValueOf = null;
                                }
                                if (th3 != null) {
                                    throw th3;
                                }
                                C19981l.m26522d(lValueOf);
                            } else {
                                C19575D.a aVarM25976h = c19575d.m25976h();
                                aVarM25976h.m25979c(C18878d.a.m25108a(c18877c.f60624f, c19599t));
                                C19575D c19575dM25978a = aVarM25976h.m25978a();
                                C24727B c24727bM30834a3 = C24758v.m30834a(m14676c().mo10956h(aVarMo10931a.m10961b()));
                                try {
                                    new C18877c(c19575dM25978a).m25107a(c24727bM30834a3);
                                    unit2 = Unit.f64582a;
                                    try {
                                        c24727bM30834a3.close();
                                    } catch (Throwable th10) {
                                        th3 = th10;
                                    }
                                } catch (Throwable th11) {
                                    try {
                                        c24727bM30834a3.close();
                                    } catch (Throwable th12) {
                                        C3408a.m5302g(th11, th12);
                                    }
                                    th3 = th11;
                                    unit2 = null;
                                }
                                if (th3 != null) {
                                    throw th3;
                                }
                                C19981l.m26522d(unit2);
                            }
                            C8427f.b bVarM10960a = aVarMo10931a.m10960a();
                            C20758g.m27349a(c19575d);
                            return bVarM10960a;
                        } catch (Exception e10) {
                            Bitmap.Config[] configArr = C20758g.f67397a;
                            try {
                                aVarMo10931a.f29230a.m10949a(false);
                            } catch (Exception unused) {
                            }
                            throw e10;
                        }
                    }
                } catch (Throwable th13) {
                    C20758g.m27349a(c19575d);
                    throw th13;
                }
            } else if (bVar != null) {
                C20758g.m27349a(bVar);
            }
        } else if (bVar != null) {
            C20758g.m27349a(bVar);
        }
        return null;
    }
}
