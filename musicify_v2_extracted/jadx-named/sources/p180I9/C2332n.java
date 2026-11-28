package p180I9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p102Ee.C1074f;
import p139G9.C1606a;
import p139G9.C1607b;
import p219K6.EnumC3240a;
import p222K9.EnumC3244a;
import p222K9.EnumC3245b;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryAnthem$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1220, 1227}, m24906m = "invokeSuspend")
public final class C2332n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public String f7575a;

    /* JADX INFO: renamed from: b */
    public int f7576b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f7577c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2322d f7578d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ EnumC3244a f7579e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f7580f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2332n(C2322d c2322d, EnumC3244a enumC3244a, String str, Continuation<? super C2332n> continuation) {
        super(2, continuation);
        this.f7578d = c2322d;
        this.f7579e = enumC3244a;
        this.f7580f = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2332n c2332n = new C2332n(this.f7578d, this.f7579e, this.f7580f, continuation);
        c2332n.f7577c = obj;
        return c2332n;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2332n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        InterfaceC4052G interfaceC4052G2;
        String str;
        C1606a c1606a;
        C1607b c1607b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f7576b;
        String str2 = this.f7580f;
        EnumC3244a enumC3244a = this.f7579e;
        C2322d c2322d = this.f7578d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            interfaceC4052G = (InterfaceC4052G) this.f7577c;
            this.f7577c = interfaceC4052G;
            this.f7576b = 1;
            if (C2322d.m3652I(c2322d, this) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f7577c;
            C8541r.m11034b(obj);
            interfaceC4052G = interfaceC4052G3;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f7575a;
            interfaceC4052G2 = (InterfaceC4052G) this.f7577c;
            C8541r.m11034b(obj);
        }
        c1606a = (C1606a) obj;
        String str3 = c2322d.f7479g;
        if (c1606a != null || (c1607b = c1606a.f5183a) == null) {
            if (c1606a != null) {
                C2322d.m3651H(c2322d, c1606a, str);
            }
            c2322d.m3675Y(true);
            C2322d.m3662X(c2322d, EnumC3245b.QUERY, null, str2, 6);
            return Unit.f64582a;
        }
        try {
            c2322d.f7480h.m3710i(c2322d.m3670P(str, c1606a));
        } catch (Exception e10) {
            C4130u0.m6265i(interfaceC4052G2.getCoroutineContext());
            e10.toString();
            EnumC3240a enumC3240a = EnumC3240a.SESSION;
            String message = e10.getMessage();
            C1074f.m1792b(c2322d.f7478f, message != null ? message : "", enumC3240a, 12);
        }
        C2322d.m3654K(c2322d, enumC3244a, c1607b);
        return Unit.f64582a;
        c2322d.f7497y = 0;
        c2322d.f7498z = 0;
        c2322d.f7471A = 0L;
        String strM3706e = c2322d.f7480h.m3706e("playlist_id_key");
        String strM3706e2 = c2322d.f7480h.m3706e("playlist_name_key");
        String str4 = strM3706e2 == null ? "" : strM3706e2;
        String strM3706e3 = c2322d.f7480h.m3706e("playlist_version_hash_key");
        this.f7577c = interfaceC4052G;
        this.f7575a = str4;
        this.f7576b = 2;
        Object objM3653J = C2322d.m3653J(this.f7578d, enumC3244a, str2, strM3706e, str4, strM3706e3, this);
        if (objM3653J != enumC18475a) {
            InterfaceC4052G interfaceC4052G4 = interfaceC4052G;
            obj = objM3653J;
            interfaceC4052G2 = interfaceC4052G4;
            str = str4;
            c1606a = (C1606a) obj;
            String str5 = c2322d.f7479g;
            if (c1606a != null) {
            }
            if (c1606a != null) {
                C2322d.m3651H(c2322d, c1606a, str);
            }
            c2322d.m3675Y(true);
            C2322d.m3662X(c2322d, EnumC3245b.QUERY, null, str2, 6);
            return Unit.f64582a;
        }
        return enumC18475a;
    }
}
