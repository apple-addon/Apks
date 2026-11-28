package com.apple.android.music.player;

import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;
import kotlin.Unit;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24116i6;
import p941x0.C24770D;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.player.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13604K0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47237a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f47238b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f47239c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f47240d;

    public /* synthetic */ C13604K0(Object obj, Object obj2, Object obj3, int i10) {
        this.f47237a = i10;
        this.f47238b = obj;
        this.f47239c = obj2;
        this.f47240d = obj3;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f47237a) {
            case 0:
                EnumC13331b.m16899F((BaseActivity) this.f47238b, (CollectionItemView) this.f47239c, (CollectionItemView) this.f47240d);
                break;
            case 1:
                ((InterfaceC18030a) this.f47238b).mo24018a(0);
                ((InterfaceC21237p) this.f47239c).invoke(0, (List) this.f47240d);
                break;
            default:
                C24116i6 c24116i6 = (C24116i6) this.f47238b;
                if (c24116i6.m30380b()) {
                    C4101g.m6221c((InterfaceC4052G) this.f47239c, null, null, new C24770D(c24116i6, null), 3);
                    ((InterfaceC25623t0) this.f47240d).setValue(Boolean.FALSE);
                }
                break;
        }
        return Unit.f64582a;
    }
}
