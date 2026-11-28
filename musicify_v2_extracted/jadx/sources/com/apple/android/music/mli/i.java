package com.apple.android.music.mli;

import I.E;
import com.apple.android.music.mediaapi.models.mli.MliProgress;
import com.apple.android.music.mediaapi.models.mli.ProgressAction;
import kotlin.Unit;
import p446w0.C6461n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f45506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f45507e;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f45503a = i10;
        this.f45504b = obj;
        this.f45505c = obj2;
        this.f45506d = obj3;
        this.f45507e = obj4;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f45503a) {
            case 0:
                MliProgress.MliProgressResult mliProgressResult = (MliProgress.MliProgressResult) this.f45507e;
                return MLIViewModel.showCompletionBanner$lambda$6((ProgressAction) this.f45504b, (MLIViewModel) this.f45505c, (MLIViewModel.a) this.f45506d, mliProgressResult);
            default:
                C6461n4 c6461n4 = (C6461n4) this.f45504b;
                c6461n4.f79433e = (E) this.f45505c;
                c6461n4.f79434f = (E) this.f45506d;
                c6461n4.f79431c = (E) this.f45507e;
                return Unit.f62964a;
        }
    }
}
