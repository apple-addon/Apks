package Sb;

import U.InterfaceC2404d;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2183e2 implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f20135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<Ba.C.d> f20136b;

    public C2183e2(String str, List<Ba.C.d> list) {
        this.f20135a = str;
        this.f20136b = list;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Ba.C c10 = Ba.C.f988a;
            List<Ba.C.d> list = this.f20136b;
            c10.d(this.f20135a, list != null ? list.size() : 0, interfaceC6988n2, BR.showDescription, 0);
        }
        return Unit.f62964a;
    }
}
