package O;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import java.util.HashMap;
import java.util.Set;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f13995b;

    public /* synthetic */ f1(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f13994a = i10;
        this.f13995b = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        InterfaceC7000t0 interfaceC7000t0 = this.f13995b;
        switch (this.f13994a) {
            case 0:
                Float f10 = (Float) obj;
                f10.getClass();
                return Float.valueOf(((Number) ((p308oi.l) interfaceC7000t0.getValue()).invoke(f10)).floatValue());
            case 1:
                p337q7.l mode = (p337q7.l) obj;
                kotlin.jvm.internal.l.g(mode, "mode");
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                interfaceC7000t0.setValue(mode);
                return Unit.f62964a;
            default:
                p200j8.A option = (p200j8.A) obj;
                kotlin.jvm.internal.l.g(option, "option");
                interfaceC7000t0.setValue(((Set) interfaceC7000t0.getValue()).contains(option) ? p042bi.L.r((Set) interfaceC7000t0.getValue(), option) : p042bi.L.v((Set) interfaceC7000t0.getValue(), option));
                return Unit.f62964a;
        }
    }
}
