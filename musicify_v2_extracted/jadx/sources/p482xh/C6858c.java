package p482xh;

import I.InterfaceC1249l;
import com.apple.android.music.ui.modal.EnumC4126u0;
import kotlin.jvm.internal.n;
import p308oi.a;
import p308oi.l;

/* JADX INFO: renamed from: xh.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6858c extends n implements a<C6870o<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnumC4126u0 f83995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Float, Float> f83996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a<Float> f83997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1249l<Float> f83998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<Object, Boolean> f83999e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6858c(EnumC4126u0 enumC4126u0, l lVar, a aVar, InterfaceC1249l interfaceC1249l, l lVar2) {
        super(0);
        this.f83995a = enumC4126u0;
        this.f83996b = lVar;
        this.f83997c = aVar;
        this.f83998d = interfaceC1249l;
        this.f83999e = lVar2;
    }

    @Override // p308oi.a
    public final C6870o<Object> invoke() {
        return new C6870o<>(this.f83995a, this.f83996b, this.f83997c, this.f83998d, this.f83999e);
    }
}
