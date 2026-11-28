package p897uc;

import android.content.Context;
import com.apple.android.music.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p651g3.InterfaceC18651k;
import p803oi.InterfaceC21238q;
import p817pc.C21600c0;
import p817pc.C21602d0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: uc.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23472s implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f78427a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f78428b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f78429c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f78430d;

    public C23472s(Context context, ArrayList arrayList, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f78427a = context;
        this.f78428b = arrayList;
        this.f78429c = interfaceC25623t0;
        this.f78430d = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        C21602d0.m28288a(this.f78427a.getString(R.string.appwidget_recently_played_title), interfaceC25604n2, 0);
        ArrayList arrayList = this.f78428b;
        if (arrayList != null) {
            C21600c0.m28287a(C23450G.m29738j(arrayList, ((Boolean) this.f78429c.getValue()).booleanValue(), ((C20618O.d) this.f78430d.getValue()).f66939c), null, null, C23454a.f78330b, interfaceC25604n2, 24576);
        }
        return Unit.f64582a;
    }
}
