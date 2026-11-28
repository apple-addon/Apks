package Xg;

import android.content.Context;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.C4061s0;
import com.apple.android.music.common.actionsheet.M;
import com.apple.android.music.common.actionsheet.PlaylistSortViewController;
import p326pg.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements p326pg.d, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f26390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26391b;

    public /* synthetic */ e(Object obj, Object obj2) {
        this.f26390a = obj;
        this.f26391b = obj2;
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return new a((String) this.f26390a, ((f.a) this.f26391b).e((Context) vVar.a(Context.class)));
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        PlaylistSortViewController.buildModels$lambda$4$lambda$3$lambda$2((M.a) this.f26390a, (PlaylistSortViewController) this.f26391b, (C4061s0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
