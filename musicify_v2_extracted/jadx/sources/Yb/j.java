package Yb;

import Sb.G3;
import U.E;
import android.os.Bundle;
import android.webkit.WebView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.radio3.RadioScheduleFragment.c;
import com.apple.android.music.ui.fragment.WebViewFragment;
import java.util.List;
import kotlin.Unit;
import p024b0.P;
import p308oi.l;
import p308oi.q;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26941a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26945e;

    public /* synthetic */ j(int i10, WebViewFragment.a aVar, InterfaceC6996r0 interfaceC6996r0, InterfaceC7000t0 interfaceC7000t0) {
        this.f26942b = i10;
        this.f26943c = aVar;
        this.f26944d = interfaceC6996r0;
        this.f26945e = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f26943c;
        Object obj3 = this.f26944d;
        Object obj4 = this.f26945e;
        switch (this.f26941a) {
            case 0:
                WebView webView = (WebView) obj;
                int i10 = WebViewFragment.f50643a;
                kotlin.jvm.internal.l.g(webView, "webView");
                InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) obj3;
                int iP = interfaceC6996r0.p();
                int i11 = this.f26942b;
                if (i11 != iP) {
                    webView.setWebViewClient((WebViewFragment.a) obj2);
                    webView.evaluateJavascript((String) ((InterfaceC7000t0) obj4).getValue(), null);
                    interfaceC6996r0.f(i11);
                }
                break;
            default:
                E LazyColumn = (E) obj;
                int i12 = RadioScheduleFragment.f48281d;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                final RadioScheduleFragment radioScheduleFragment = (RadioScheduleFragment) obj4;
                E.f(LazyColumn, null, new H0.h(2084732565, radioScheduleFragment.new c(), true), 3);
                E.f(LazyColumn, null, p300oa.a.f67112b, 3);
                q qVar = new q() { // from class: oa.j
                    @Override // p308oi.q
                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                        int iIntValue = ((Integer) obj5).intValue();
                        List<? extends MediaEntity> entitiesInShelf = (List) obj6;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj7;
                        int i13 = RadioScheduleFragment.f48281d;
                        kotlin.jvm.internal.l.g(entitiesInShelf, "entitiesInShelf");
                        kotlin.jvm.internal.l.g(targetType, "targetType");
                        Bundle bundle = new Bundle();
                        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                        radioScheduleFragment.onLockupClicked(iIntValue, entitiesInShelf, bundle);
                        return Unit.f62964a;
                    }
                };
                P p8 = new P(radioScheduleFragment, 1);
                G3.a(LazyColumn, (O0.i) obj2, this.f26942b, (List) obj3, null, qVar, p8, 18);
                E.f(LazyColumn, null, p300oa.a.f67113c, 3);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ j(O0.i iVar, int i10, List list, RadioScheduleFragment radioScheduleFragment) {
        this.f26943c = iVar;
        this.f26942b = i10;
        this.f26944d = list;
        this.f26945e = radioScheduleFragment;
    }
}
