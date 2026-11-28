package com.apple.android.music.profiles;

import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f47775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f47777d;

    public /* synthetic */ k0(int i10, int i11, Object obj, Object obj2) {
        this.f47774a = i11;
        this.f47776c = obj;
        this.f47775b = i10;
        this.f47777d = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f47774a) {
            case 0:
                ((p308oi.p) this.f47776c).invoke(Integer.valueOf(this.f47775b), (List) this.f47777d);
                break;
            default:
                L0.s(4, this.f47775b, (PlayerActivity) this.f47777d, (CollectionItemView) this.f47776c);
                break;
        }
        return Unit.f62964a;
    }
}
