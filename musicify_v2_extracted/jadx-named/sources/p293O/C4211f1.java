package p293O;

import bi.C10060L;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import java.util.HashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p710j8.C19327A;
import p803oi.InterfaceC21233l;
import p828q7.EnumC21868l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: O.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4211f1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14170a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f14171b;

    public /* synthetic */ C4211f1(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f14170a = i10;
        this.f14171b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC25623t0 interfaceC25623t0 = this.f14171b;
        switch (this.f14170a) {
            case 0:
                Float f10 = (Float) obj;
                f10.getClass();
                return Float.valueOf(((Number) ((InterfaceC21233l) interfaceC25623t0.getValue()).invoke(f10)).floatValue());
            case 1:
                EnumC21868l mode = (EnumC21868l) obj;
                C19981l.m26525g(mode, "mode");
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                interfaceC25623t0.setValue(mode);
                return Unit.f64582a;
            default:
                C19327A option = (C19327A) obj;
                C19981l.m26525g(option, "option");
                interfaceC25623t0.setValue(((Set) interfaceC25623t0.getValue()).contains(option) ? C10060L.m14335r((Set) interfaceC25623t0.getValue(), option) : C10060L.m14339v((Set) interfaceC25623t0.getValue(), option));
                return Unit.f64582a;
        }
    }
}
