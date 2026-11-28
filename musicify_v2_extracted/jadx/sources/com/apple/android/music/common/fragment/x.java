package com.apple.android.music.common.fragment;

import O4.J;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p242la.C5328d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41610c;

    public /* synthetic */ x(Object obj, int i10, Object obj2) {
        this.f41608a = i10;
        this.f41609b = obj;
        this.f41610c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f41608a) {
            case 0:
                return Boolean.valueOf(!((NavHostContainerFragment) this.f41609b).isHidden() ? ((J) this.f41610c).f() : false);
            default:
                ((C5328d) this.f41609b).f63896e.invoke((MediaEntity) this.f41610c);
                return Unit.f62964a;
        }
    }
}
