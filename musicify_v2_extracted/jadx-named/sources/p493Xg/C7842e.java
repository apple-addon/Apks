package p493Xg;

import android.content.Context;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C14614s0;
import com.apple.android.music.common.actionsheet.C11628M;
import com.apple.android.music.common.actionsheet.PlaylistSortViewController;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: Xg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C7842e implements InterfaceC21642d, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f26743a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26744b;

    public /* synthetic */ C7842e(Object obj, Object obj2) {
        this.f26743a = obj;
        this.f26744b = obj2;
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return new C7838a((String) this.f26743a, ((C7843f.a) this.f26744b).mo3206e((Context) c21660v.mo28302a(Context.class)));
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        PlaylistSortViewController.buildModels$lambda$4$lambda$3$lambda$2((C11628M.a) this.f26743a, (PlaylistSortViewController) this.f26744b, (C14614s0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
