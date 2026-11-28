package p508Yb;

import android.os.Bundle;
import android.webkit.WebView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.p586ui.fragment.WebViewFragment;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.radio3.RadioScheduleFragment.C14277c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p389Sb.C5868G3;
import p418U.InterfaceC6502E;
import p558b0.C9626P;
import p795oa.C21145a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Yb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7976j implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27307a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f27308b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f27309c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f27310d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f27311e;

    public /* synthetic */ C7976j(int i10, WebViewFragment.C15360a c15360a, InterfaceC25617r0 interfaceC25617r0, InterfaceC25623t0 interfaceC25623t0) {
        this.f27308b = i10;
        this.f27309c = c15360a;
        this.f27310d = interfaceC25617r0;
        this.f27311e = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f27309c;
        Object obj3 = this.f27310d;
        Object obj4 = this.f27311e;
        switch (this.f27307a) {
            case 0:
                WebView webView = (WebView) obj;
                int i10 = WebViewFragment.f52016a;
                C19981l.m26525g(webView, "webView");
                InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) obj3;
                int iMo31950p = interfaceC25617r0.mo31950p();
                int i11 = this.f27308b;
                if (i11 != iMo31950p) {
                    webView.setWebViewClient((WebViewFragment.C15360a) obj2);
                    webView.evaluateJavascript((String) ((InterfaceC25623t0) obj4).getValue(), null);
                    interfaceC25617r0.mo31949f(i11);
                }
                break;
            default:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                int i12 = RadioScheduleFragment.f49582d;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                final RadioScheduleFragment radioScheduleFragment = (RadioScheduleFragment) obj4;
                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(2084732565, radioScheduleFragment.new C14277c(), true), 3);
                InterfaceC6502E.m8744f(LazyColumn, null, C21145a.f68786b, 3);
                InterfaceC21238q interfaceC21238q = new InterfaceC21238q() { // from class: oa.j
                    @Override // p803oi.InterfaceC21238q
                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                        int iIntValue = ((Integer) obj5).intValue();
                        List<? extends MediaEntity> entitiesInShelf = (List) obj6;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj7;
                        int i13 = RadioScheduleFragment.f49582d;
                        C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                        C19981l.m26525g(targetType, "targetType");
                        Bundle bundle = new Bundle();
                        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                        radioScheduleFragment.onLockupClicked(iIntValue, entitiesInShelf, bundle);
                        return Unit.f64582a;
                    }
                };
                C9626P c9626p = new C9626P(radioScheduleFragment, 1);
                C5868G3.m8331a(LazyColumn, (InterfaceC4280i) obj2, this.f27308b, (List) obj3, null, interfaceC21238q, c9626p, 18);
                InterfaceC6502E.m8744f(LazyColumn, null, C21145a.f68787c, 3);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C7976j(InterfaceC4280i interfaceC4280i, int i10, List list, RadioScheduleFragment radioScheduleFragment) {
        this.f27309c = interfaceC4280i;
        this.f27308b = i10;
        this.f27310d = list;
        this.f27311e = radioScheduleFragment;
    }
}
