package Ia;

import J4.C1483x;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.L0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends p.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f7562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f7563e;

    public e(f fVar, LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f7562d = fVar;
        this.f7563e = libraryDetailsPageFragment;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int g(RecyclerView recyclerView, RecyclerView.D viewHolder) {
        int contentType;
        l.g(recyclerView, "recyclerView");
        l.g(viewHolder, "viewHolder");
        Z6.f fVar = this.f7562d.f7565a;
        CollectionItemView itemAtIndex = fVar != null ? fVar.getItemAtIndex(viewHolder.c()) : null;
        boolean z10 = false;
        if (itemAtIndex == null || !itemAtIndex.isAvailable() || ((contentType = itemAtIndex.getContentType()) != 1 && contentType != 2 && contentType != 30 && contentType != 27)) {
            return 0;
        }
        this.f7562d.getClass();
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null) {
            Bundle bundleG = c1483x.g();
            l.f(bundleG, "getSessionExtras(...)");
            z10 = bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE);
        }
        return (z10 ? 12 : 4) << 8;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void o(Canvas c10, RecyclerView recyclerView, RecyclerView.D viewHolder, float f10, float f11, int i10, boolean z10) {
        int i11;
        int right;
        int i12;
        Bundle bundleG;
        l.g(c10, "c");
        l.g(viewHolder, "viewHolder");
        View itemView = viewHolder.f33215a;
        l.f(itemView, "itemView");
        if (i10 == 1) {
            int bottom = itemView.getBottom() - itemView.getTop();
            f fVar = this.f7562d;
            fVar.getClass();
            C1483x c1483x = p182ia.a.f59746f;
            boolean z11 = (c1483x == null || (bundleG = c1483x.g()) == null) ? false : bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION);
            Drawable drawable = null;
            if (!z10) {
                fVar.f7566b.setBounds(0, 0, 0, 0);
            } else if (f10 < 0.0f) {
                Z6.f fVar2 = fVar.f7565a;
                CollectionItemView itemAtIndex = fVar2 != null ? fVar2.getItemAtIndex(viewHolder.c()) : null;
                if (itemAtIndex != null) {
                    itemAtIndex.getTitle();
                }
                if (itemAtIndex != null) {
                    itemAtIndex.isDownloaded();
                }
                if (itemAtIndex != null) {
                    itemAtIndex.isInLibrary();
                }
                if (itemAtIndex == null || itemAtIndex.getContentType() == 0 || itemAtIndex.isLoading() || (itemAtIndex.isDownloaded() && itemAtIndex.isInLibrary())) {
                    i12 = R.color.swipe_delete_action_bg;
                } else {
                    i12 = (itemAtIndex.isInLibrary() && !itemAtIndex.isDownloaded()) ? R.color.swipe_download_action_bg : R.color.swipe_add_action_bg;
                }
                ColorDrawable colorDrawable = fVar.f7566b;
                l.e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                colorDrawable.setColor(recyclerView.getContext().getColor(i12));
                fVar.f7566b.setBounds(itemView.getRight() + ((int) f10), itemView.getTop(), itemView.getRight(), itemView.getBottom());
            } else {
                ColorDrawable colorDrawable2 = fVar.f7566b;
                l.e(colorDrawable2, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                colorDrawable2.setColor(z11 ? itemView.getContext().getColor(R.color.swipe_play_last_action_bg) : itemView.getContext().getColor(R.color.swipe_play_next_action_bg));
                fVar.f7566b.setBounds(itemView.getLeft(), itemView.getTop(), itemView.getLeft() + ((int) f10), itemView.getBottom());
            }
            fVar.f7566b.draw(c10);
            Z6.f fVar3 = fVar.f7565a;
            CollectionItemView itemAtIndex2 = fVar3 != null ? fVar3.getItemAtIndex(viewHolder.c()) : null;
            if (f10 >= 0) {
                drawable = z11 ? fVar.f7571g : fVar.f7570f;
            } else if (itemAtIndex2 == null || itemAtIndex2.getContentType() == 0 || itemAtIndex2.isLoading() || (itemAtIndex2.isDownloaded() && itemAtIndex2.isInLibrary())) {
                drawable = fVar.f7567c;
            } else if (!itemAtIndex2.isInLibrary()) {
                drawable = fVar.f7568d;
            } else if (!itemAtIndex2.isDownloaded()) {
                drawable = fVar.f7569e;
            }
            if (z10) {
                int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
                int intrinsicWidth2 = drawable != null ? drawable.getIntrinsicWidth() : 0;
                int iA = G3.f.a(bottom, intrinsicWidth2, 2, itemView.getTop());
                int i13 = intrinsicWidth2 + iA;
                if (f10 < 0) {
                    right = itemView.getRight() + ((int) f10) + fVar.f7572h;
                    i11 = intrinsicWidth + right;
                } else {
                    int left = (itemView.getLeft() + ((int) f10)) - fVar.f7572h;
                    int i14 = left - intrinsicWidth;
                    i11 = left;
                    right = i14;
                }
                if (drawable != null) {
                    drawable.setBounds(right, iA, i11, i13);
                }
            } else if (drawable != null) {
                drawable.setBounds(0, 0, 0, 0);
            }
            if (drawable != null) {
                drawable.draw(c10);
            }
        }
        super.o(c10, recyclerView, viewHolder, f10, f11, i10, z10);
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean q(RecyclerView recyclerView, RecyclerView.D viewHolder, RecyclerView.D d10) {
        l.g(recyclerView, "recyclerView");
        l.g(viewHolder, "viewHolder");
        return false;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void t(RecyclerView.D viewHolder, int i10) {
        Bundle bundleG;
        l.g(viewHolder, "viewHolder");
        int iC = viewHolder.c();
        Z6.f fVar = this.f7562d.f7565a;
        CollectionItemView itemAtIndex = fVar != null ? fVar.getItemAtIndex(viewHolder.c()) : null;
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f7563e;
        if (i10 != 4) {
            C1483x c1483x = p182ia.a.f59746f;
            if ((c1483x == null || (bundleG = c1483x.g()) == null) ? false : bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION)) {
                if (itemAtIndex == null) {
                    return;
                }
                itemAtIndex.getTitle();
                itemAtIndex.getId();
                itemAtIndex.getPersistentId();
                libraryDetailsPageFragment.f43800U.h(iC);
                h9.c cVar = libraryDetailsPageFragment.f43801V;
                com.apple.android.music.metrics.b.P(cVar.K(), itemAtIndex);
                L0.b(cVar.f41704x, cVar.K(), itemAtIndex);
                return;
            }
            if (itemAtIndex == null) {
                return;
            }
            itemAtIndex.getTitle();
            itemAtIndex.getId();
            itemAtIndex.getPersistentId();
            libraryDetailsPageFragment.f43800U.h(iC);
            h9.c cVar2 = libraryDetailsPageFragment.f43801V;
            com.apple.android.music.metrics.b.Q(cVar2.K(), itemAtIndex);
            BaseActivity context = cVar2.K();
            F9.a aVar = cVar2.f41704x;
            L0 l10 = L0.f45981a;
            l.g(context, "context");
            L0.C(itemAtIndex, context, aVar, 2, null);
            return;
        }
        if (itemAtIndex == null || itemAtIndex.getContentType() == 0 || itemAtIndex.isLoading() || (itemAtIndex.isDownloaded() && itemAtIndex.isInLibrary())) {
            if (itemAtIndex == null) {
                return;
            }
            itemAtIndex.getTitle();
            itemAtIndex.getId();
            itemAtIndex.getPersistentId();
            libraryDetailsPageFragment.f43800U.h(iC);
            h9.c cVar3 = libraryDetailsPageFragment.f43801V;
            cVar3.v0(itemAtIndex, cVar3.f41691H);
            return;
        }
        if (!itemAtIndex.isInLibrary()) {
            itemAtIndex.getTitle();
            itemAtIndex.getId();
            itemAtIndex.getPersistentId();
            libraryDetailsPageFragment.f43800U.h(iC);
            libraryDetailsPageFragment.f43801V.t(null, itemAtIndex);
            return;
        }
        if (itemAtIndex.isDownloaded()) {
            return;
        }
        itemAtIndex.getTitle();
        itemAtIndex.getId();
        itemAtIndex.getPersistentId();
        libraryDetailsPageFragment.f43800U.h(iC);
        libraryDetailsPageFragment.f43801V.t(null, itemAtIndex);
    }
}
