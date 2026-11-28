package Rb;

import com.apple.android.music.R;
import com.apple.android.music.groupings.EditorialGroupingViewFragment;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17004a;

    public /* synthetic */ l(int i10) {
        this.f17004a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f17004a) {
            case 0:
                return new A((String) null, 3);
            case 1:
                return Unit.f62964a;
            case 2:
                int i10 = EditorialGroupingViewFragment.f43256j;
                return p042bi.o.v(new p160h8.a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
            case 3:
                return Unit.f62964a;
            case 4:
                return C4.f.h(null);
            case 5:
                return SendSMSViewKt.SendSMSView$lambda$7$lambda$6();
            case 6:
                p036bc.a aVar = p036bc.t.f35860a;
                return new p258m7.d(F3.m.L(aVar.f35667z), F3.m.L(aVar.f35614A), F3.m.L(aVar.f35615B), F3.m.L(aVar.f35665x), F3.m.L(aVar.f35616C), F3.m.L(aVar.f35617D), F3.m.L(aVar.f35666y), F3.m.L(aVar.f35619F), F3.m.L(aVar.f35623J), F3.m.L(aVar.f35620G), F3.m.L(aVar.f35621H));
            default:
                return BaseMediaApiRoomViewModel.mEpoxyBundle_delegate$lambda$0();
        }
    }
}
