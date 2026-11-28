package com.apple.android.music.library3;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13043x0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.b f46038a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.b f46039b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC6565j.a f46040c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6562g f46041d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f46042e;

    public C13043x0(float f10, C6562g c6562g, AbstractC6565j.a aVar, AbstractC6565j.b bVar, AbstractC6565j.b bVar2) {
        this.f46038a = bVar;
        this.f46039b = bVar2;
        this.f46040c = aVar;
        this.f46041d = c6562g;
        this.f46042e = f10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6561f.m8854c(constrainAs, this.f46038a, this.f46039b, 0.0f, 0.0f, 124);
        C6562g c6562g = this.f46041d;
        C6561f.m8853b(constrainAs, this.f46040c, c6562g.f22071e, 0.0f, this.f46042e, 0.0f, C13449BR.displayTextTitle);
        constrainAs.m8855d(new C6578w("spread"));
        return Unit.f64582a;
    }
}
