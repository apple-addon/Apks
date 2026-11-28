package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C14614s0;
import com.apple.android.music.C15342t0;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p493Xg.C7842e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00040\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/common/actionsheet/M$a;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;)V", "playlistSortOptions", "", "buildModels", "([Lcom/apple/android/music/common/actionsheet/M$a;)V", "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "getViewModel", "()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "contextRef", "Ljava/lang/ref/WeakReference;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistSortViewController extends TypedEpoxyController<C11628M.a[]> {
    public static final int $stable = 8;
    private final WeakReference<Context> contextRef;
    private final PlaylistSortViewModel viewModel;

    public PlaylistSortViewController(Context context, PlaylistSortViewModel viewModel) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.contextRef = new WeakReference<>(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2(C11628M.a aVar, PlaylistSortViewController playlistSortViewController, C14614s0 c14614s0, AbstractC10432l.a aVar2, int i10) {
        aVar2.f38088a.f31017d.setOnClickListener(new ViewOnClickListenerC11631P(aVar, 0, playlistSortViewController));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$4$lambda$3$lambda$2$lambda$1(C11628M.a aVar, PlaylistSortViewController playlistSortViewController, View view) {
        PlaylistSortViewModel viewModel = playlistSortViewController.viewModel;
        aVar.getClass();
        C19981l.m26525g(viewModel, "viewModel");
        viewModel.setSortSelection(Integer.valueOf(aVar.mo15898e()));
        viewModel.postEvent(0);
    }

    public final PlaylistSortViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(C11628M.a[] playlistSortOptions) {
        Context contextM15193a = this.contextRef.get();
        if (contextM15193a == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        C15342t0 c15342t0 = new C15342t0();
        String string = contextM15193a.getString(R.string.playlist_sort_actionsheet_title);
        C19981l.m26524f(string, "getString(...)");
        c15342t0.m14991t();
        c15342t0.f51968k = string;
        c15342t0.m14988p("title");
        add(c15342t0);
        if (playlistSortOptions != null) {
            for (C11628M.a aVar : playlistSortOptions) {
                C14614s0 c14614s0 = new C14614s0();
                String string2 = contextM15193a.getString(aVar.mo15899g());
                c14614s0.m14991t();
                c14614s0.f50062l = string2;
                c14614s0.m14990r(Integer.valueOf(aVar.ordinal()));
                if (this.viewModel.getSortDescriptor() != null) {
                    int iMo15898e = aVar.mo15898e();
                    Integer sortDescriptor = this.viewModel.getSortDescriptor();
                    if (sortDescriptor != null && iMo15898e == sortDescriptor.intValue()) {
                        c14614s0.m14991t();
                        c14614s0.f50063x = true;
                        Integer sortOrdering = this.viewModel.getSortOrdering();
                        c14614s0.m14991t();
                        c14614s0.f50064y = sortOrdering;
                    }
                }
                C7842e c7842e = new C7842e(aVar, this);
                c14614s0.m14991t();
                c14614s0.f50061k = c7842e;
                add(c14614s0);
            }
        }
    }
}
