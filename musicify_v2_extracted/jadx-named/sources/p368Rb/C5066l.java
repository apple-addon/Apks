package p368Rb;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.groupings.EditorialGroupingViewFragment;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import kotlin.Unit;
import p048C4.C0558f;
import p112F3.C1255m;
import p568bc.C9916a;
import p568bc.C9935t;
import p669h8.C18884a;
import p763m7.C20585d;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Rb.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5066l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17220a;

    public /* synthetic */ C5066l(int i10) {
        this.f17220a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17220a) {
            case 0:
                return new C5046A((String) null, 3);
            case 1:
                return Unit.f64582a;
            case 2:
                int i10 = EditorialGroupingViewFragment.f44472j;
                return C10076o.m14392v(new C18884a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 3:
                return Unit.f64582a;
            case 4:
                return C0558f.m1093h(null);
            case 5:
                return SendSMSViewKt.SendSMSView$lambda$7$lambda$6();
            case 6:
                C9916a c9916a = C9935t.f36415a;
                return new C20585d(C1255m.m2187L(c9916a.f36216z), C1255m.m2187L(c9916a.f36161A), C1255m.m2187L(c9916a.f36162B), C1255m.m2187L(c9916a.f36214x), C1255m.m2187L(c9916a.f36163C), C1255m.m2187L(c9916a.f36164D), C1255m.m2187L(c9916a.f36215y), C1255m.m2187L(c9916a.f36166F), C1255m.m2187L(c9916a.f36170J), C1255m.m2187L(c9916a.f36167G), C1255m.m2187L(c9916a.f36168H));
            default:
                return BaseMediaApiRoomViewModel.mEpoxyBundle_delegate$lambda$0();
        }
    }
}
