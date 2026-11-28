package com.apple.android.music.mli;

import com.apple.android.music.mediaapi.models.mli.MliProgress;
import com.apple.android.music.mediaapi.models.mli.ProgressAction;
import kotlin.Unit;
import p170I.InterfaceC2049E;
import p803oi.InterfaceC21222a;
import p920w0.C24154n4;

/* JADX INFO: renamed from: com.apple.android.music.mli.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13360i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46746a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f46747b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f46748c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f46749d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f46750e;

    public /* synthetic */ C13360i(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f46746a = i10;
        this.f46747b = obj;
        this.f46748c = obj2;
        this.f46749d = obj3;
        this.f46750e = obj4;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f46746a) {
            case 0:
                MliProgress.MliProgressResult mliProgressResult = (MliProgress.MliProgressResult) this.f46750e;
                return MLIViewModel.showCompletionBanner$lambda$6((ProgressAction) this.f46747b, (MLIViewModel) this.f46748c, (MLIViewModel.InterfaceC13342a) this.f46749d, mliProgressResult);
            default:
                C24154n4 c24154n4 = (C24154n4) this.f46747b;
                c24154n4.f81237e = (InterfaceC2049E) this.f46748c;
                c24154n4.f81238f = (InterfaceC2049E) this.f46749d;
                c24154n4.f81235c = (InterfaceC2049E) this.f46750e;
                return Unit.f64582a;
        }
    }
}
