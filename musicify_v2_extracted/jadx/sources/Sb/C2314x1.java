package Sb;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import java.util.HashMap;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2314x1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f20556b;

    public /* synthetic */ C2314x1(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f20555a = i10;
        this.f20556b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC7000t0 interfaceC7000t0 = this.f20556b;
        switch (this.f20555a) {
            case 0:
                interfaceC7000t0.setValue(Boolean.valueOf(!((Boolean) interfaceC7000t0.getValue()).booleanValue()));
                return Unit.f62964a;
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                return Boolean.valueOf(((K6.b) interfaceC7000t0.getValue()) != null);
            default:
                interfaceC7000t0.setValue(Boolean.FALSE);
                return Unit.f62964a;
        }
    }
}
