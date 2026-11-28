package p180I9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p139G9.C1606a;
import p139G9.C1607b;
import p139G9.C1612g;
import p222K9.C3250g;
import p222K9.EnumC3244a;
import p222K9.EnumC3245b;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$initializeAnthem$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1188}, m24906m = "invokeSuspend")
public final class C2331m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public String f7571a;

    /* JADX INFO: renamed from: b */
    public int f7572b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f7573c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2322d f7574d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2331m(C2322d c2322d, Continuation<? super C2331m> continuation) {
        super(2, continuation);
        this.f7574d = c2322d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2331m c2331m = new C2331m(this.f7574d, continuation);
        c2331m.f7573c = obj;
        return c2331m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2331m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        String str;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f7572b;
        C2322d c2322d = this.f7574d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f7573c;
            String str2 = c2322d.f7479g;
            String strM3706e = c2322d.f7480h.m3706e("playlist_id_key");
            String strM3706e2 = c2322d.f7480h.m3706e("playlist_name_key");
            if (strM3706e2 == null) {
                strM3706e2 = "";
            }
            String str3 = strM3706e2;
            String strM3706e3 = c2322d.f7480h.m3706e("playlist_version_hash_key");
            C1612g c1612g = c2322d.f7496x;
            List<C3250g> listMo27837b = c2322d.f7480h.f7627a.f10845b.mo27837b();
            this.f7573c = interfaceC4052G2;
            this.f7571a = str3;
            this.f7572b = 1;
            Object objM2705e = c1612g.m2705e(strM3706e, str3, strM3706e3, listMo27837b, this);
            if (objM2705e == enumC18475a) {
                return enumC18475a;
            }
            obj = objM2705e;
            interfaceC4052G = interfaceC4052G2;
            str = str3;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f7571a;
            interfaceC4052G = (InterfaceC4052G) this.f7573c;
            C8541r.m11034b(obj);
        }
        C1606a c1606a = (C1606a) obj;
        String str4 = c2322d.f7479g;
        C1607b c1607b = c1606a.f5183a;
        if (c1607b == null) {
            C2322d.m3651H(c2322d, c1606a, str);
            C2322d.m3662X(c2322d, EnumC3245b.INITIALIZE, null, null, 14);
            return Unit.f64582a;
        }
        try {
            c2322d.f7480h.m3710i(c2322d.m3670P(str, c1606a));
        } catch (Exception e10) {
            C4130u0.m6265i(interfaceC4052G.getCoroutineContext());
            e10.toString();
        }
        C2322d.m3654K(c2322d, EnumC3244a.INIT, c1607b);
        return Unit.f64582a;
    }
}
