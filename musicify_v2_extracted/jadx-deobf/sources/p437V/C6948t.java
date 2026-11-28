package p437V;

import bi.C10087z;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.metrics.C13332c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p282N8.InterfaceC3945q;
import p457W.C7365z0;
import p723k0.C19632b;
import p740l0.C20003D0;
import p740l0.C20009G0;
import p740l0.C20085m1;
import p740l0.InterfaceC20089o;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;
import p932wc.InterfaceC24677b;
import p984z0.C25538M;
import p984z0.InterfaceC25623t0;
import p985z1.C25664W;
import pa.C21546a;
import sa.C23144l;

/* JADX INFO: renamed from: V.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6948t implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23458a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23459b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f23460c;

    public /* synthetic */ C6948t(Object obj, int i10, Object obj2) {
        this.f23458a = i10;
        this.f23459b = obj;
        this.f23460c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f23458a) {
            case 0:
                C6941m c6941m = (C6941m) ((C25538M) this.f23459b).getValue();
                C6924Z c6924z = (C6924Z) this.f23460c;
                return new C6946r(c6924z, c6941m, new C7365z0((C23535f) c6924z.f23379d.f23342e.getValue(), c6941m));
            case 1:
                ((InterfaceC25623t0) this.f23460c).setValue(C10087z.f36821a);
                C13332c.m16937h((InterfaceC3945q) this.f23459b, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                return Unit.f64582a;
            case 2:
                C20085m1 c20085m1 = (C20085m1) this.f23459b;
                c20085m1.getClass();
                C19632b c19632bM26202b = c20085m1.f64948a.m26202b();
                C20009G0 c20009g0 = (C20009G0) c20085m1.f64952e.getValue();
                C20003D0 c20003d0 = new C20003D0();
                c20003d0.f64646a = new int[30];
                StringBuilder sb2 = new StringBuilder();
                int i10 = 0;
                boolean z10 = false;
                int i11 = 0;
                while (i10 < c19632bM26202b.f63340c.length()) {
                    int iCodePointAt = Character.codePointAt(c19632bM26202b, i10);
                    int iMo14018a = ((InterfaceC20089o) this.f23460c).mo14018a(i11, iCodePointAt);
                    int iCharCount = Character.charCount(iCodePointAt);
                    if (iMo14018a != iCodePointAt) {
                        c20003d0.m26540c(sb2.length(), sb2.length() + iCharCount, Character.charCount(iMo14018a));
                        z10 = true;
                    }
                    sb2.appendCodePoint(iMo14018a);
                    i10 += iCharCount;
                    i11++;
                }
                String string = sb2.toString();
                C19981l.m26524f(string, "toString(...)");
                CharSequence charSequence = z10 ? string : c19632bM26202b;
                if (charSequence == c19632bM26202b) {
                    return null;
                }
                long jM26634a = C20085m1.a.m26634a(c19632bM26202b.f63341d, c20003d0, c20009g0);
                C25664W c25664w = c19632bM26202b.f63342e;
                return new C20085m1.b(new C19632b(charSequence, jM26634a, c25664w != null ? new C25664W(C20085m1.a.m26634a(c25664w.f88247a, c20003d0, c20009g0)) : null, null, null, null, 56), c20003d0);
            case 3:
                ((C20227d) this.f23459b).f65530e.invoke((MediaEntity) this.f23460c);
                return Unit.f64582a;
            case 4:
                InterfaceC24677b interfaceC24677b = ((C23144l) this.f23459b).f77271d;
                if (interfaceC24677b == null) {
                    C19981l.m26531m("groupActivities");
                    throw null;
                }
                C21546a c21546a = (C21546a) this.f23460c;
                interfaceC24677b.mo30686b(c21546a.f69882a, c21546a.f69883b, c21546a.f69884c, c21546a.f69885d);
                return Unit.f64582a;
            default:
                ((InterfaceC21233l) this.f23459b).invoke(((MusicSummaries) this.f23460c).unwrapEntity());
                return Unit.f64582a;
        }
    }
}
