package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C4061s0;
import com.apple.android.music.C4083t0;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00040\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/common/actionsheet/M$a;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;)V", "playlistSortOptions", "", "buildModels", "([Lcom/apple/android/music/common/actionsheet/M$a;)V", "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "getViewModel", "()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "contextRef", "Ljava/lang/ref/WeakReference;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistSortViewController extends TypedEpoxyController<M.a[]> {
    public static final int $stable = 8;
    private final WeakReference<Context> contextRef;
    private final PlaylistSortViewModel viewModel;

    public PlaylistSortViewController(Context context, PlaylistSortViewModel viewModel) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.contextRef = new WeakReference<>(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2(M.a aVar, PlaylistSortViewController playlistSortViewController, C4061s0 c4061s0, AbstractC3235l.a aVar2, int i10) {
        aVar2.f37500a.f30564d.setOnClickListener(new P(aVar, 0, playlistSortViewController));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2$lambda$1(M.a aVar, PlaylistSortViewController playlistSortViewController, View view) {
        PlaylistSortViewModel viewModel = playlistSortViewController.viewModel;
        aVar.getClass();
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        viewModel.setSortSelection(Integer.valueOf(aVar.e()));
        viewModel.postEvent(0);
    }

    public final PlaylistSortViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(M.a[] playlistSortOptions) {
        Context contextA = this.contextRef.get();
        if (contextA == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        C4083t0 c4083t0 = new C4083t0();
        String string = contextA.getString(R.string.playlist_sort_actionsheet_title);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        c4083t0.t();
        c4083t0.f50597k = string;
        c4083t0.p("title");
        add(c4083t0);
        if (playlistSortOptions != null) {
            for (M.a aVar : playlistSortOptions) {
                C4061s0 c4061s0 = new C4061s0();
                String string2 = contextA.getString(aVar.g());
                c4061s0.t();
                c4061s0.l = string2;
                c4061s0.r(Integer.valueOf(aVar.ordinal()));
                if (this.viewModel.getSortDescriptor() != null) {
                    int iE = aVar.e();
                    Integer sortDescriptor = this.viewModel.getSortDescriptor();
                    if (sortDescriptor != null && iE == sortDescriptor.intValue()) {
                        c4061s0.t();
                        c4061s0.f48701x = true;
                        Integer sortOrdering = this.viewModel.getSortOrdering();
                        c4061s0.t();
                        c4061s0.f48702y = sortOrdering;
                    }
                }
                Xg.e eVar = new Xg.e(aVar, this);
                c4061s0.t();
                c4061s0.f48700k = eVar;
                add(c4061s0);
            }
        }
    }
}
