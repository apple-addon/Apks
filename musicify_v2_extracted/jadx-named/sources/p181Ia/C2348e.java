package p181Ia;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13606L0;
import kotlin.jvm.internal.C19981l;
import p118F9.C1355a;
import p133G3.C1491f;
import p196J4.C2806x;
import p524Z6.InterfaceC8239f;
import p670h9.C18888c;
import p692ia.C19132a;

/* JADX INFO: renamed from: Ia.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2348e extends C9447p.d {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2349f f7642d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ LibraryDetailsPageFragment f7643e;

    public C2348e(C2349f c2349f, LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f7642d = c2349f;
        this.f7643e = libraryDetailsPageFragment;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: g */
    public final int mo3723g(RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder) {
        int contentType;
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(viewHolder, "viewHolder");
        InterfaceC8239f interfaceC8239f = this.f7642d.f7645a;
        CollectionItemView itemAtIndex = interfaceC8239f != null ? interfaceC8239f.getItemAtIndex(viewHolder.m13514c()) : null;
        boolean z10 = false;
        if (itemAtIndex == null || !itemAtIndex.isAvailable() || ((contentType = itemAtIndex.getContentType()) != 1 && contentType != 2 && contentType != 30 && contentType != 27)) {
            return 0;
        }
        this.f7642d.getClass();
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null) {
            Bundle bundleM4108g = c2806x.m4108g();
            C19981l.m26524f(bundleM4108g, "getSessionExtras(...)");
            z10 = bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE);
        }
        return (z10 ? 12 : 4) << 8;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: o */
    public final void mo3724o(Canvas c10, RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder, float f10, float f11, int i10, boolean z10) {
        int i11;
        int right;
        int i12;
        Bundle bundleM4108g;
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(viewHolder, "viewHolder");
        View itemView = viewHolder.f33718a;
        C19981l.m26524f(itemView, "itemView");
        if (i10 == 1) {
            int bottom = itemView.getBottom() - itemView.getTop();
            C2349f c2349f = this.f7642d;
            c2349f.getClass();
            C2806x c2806x = C19132a.f61314f;
            boolean z11 = (c2806x == null || (bundleM4108g = c2806x.m4108g()) == null) ? false : bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION);
            Drawable drawable = null;
            if (!z10) {
                c2349f.f7646b.setBounds(0, 0, 0, 0);
            } else if (f10 < 0.0f) {
                InterfaceC8239f interfaceC8239f = c2349f.f7645a;
                CollectionItemView itemAtIndex = interfaceC8239f != null ? interfaceC8239f.getItemAtIndex(viewHolder.m13514c()) : null;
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
                ColorDrawable colorDrawable = c2349f.f7646b;
                C19981l.m26523e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                colorDrawable.setColor(recyclerView.getContext().getColor(i12));
                c2349f.f7646b.setBounds(itemView.getRight() + ((int) f10), itemView.getTop(), itemView.getRight(), itemView.getBottom());
            } else {
                ColorDrawable colorDrawable2 = c2349f.f7646b;
                C19981l.m26523e(colorDrawable2, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                colorDrawable2.setColor(z11 ? itemView.getContext().getColor(R.color.swipe_play_last_action_bg) : itemView.getContext().getColor(R.color.swipe_play_next_action_bg));
                c2349f.f7646b.setBounds(itemView.getLeft(), itemView.getTop(), itemView.getLeft() + ((int) f10), itemView.getBottom());
            }
            c2349f.f7646b.draw(c10);
            InterfaceC8239f interfaceC8239f2 = c2349f.f7645a;
            CollectionItemView itemAtIndex2 = interfaceC8239f2 != null ? interfaceC8239f2.getItemAtIndex(viewHolder.m13514c()) : null;
            if (f10 >= 0) {
                drawable = z11 ? c2349f.f7651g : c2349f.f7650f;
            } else if (itemAtIndex2 == null || itemAtIndex2.getContentType() == 0 || itemAtIndex2.isLoading() || (itemAtIndex2.isDownloaded() && itemAtIndex2.isInLibrary())) {
                drawable = c2349f.f7647c;
            } else if (!itemAtIndex2.isInLibrary()) {
                drawable = c2349f.f7648d;
            } else if (!itemAtIndex2.isDownloaded()) {
                drawable = c2349f.f7649e;
            }
            if (z10) {
                int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
                int intrinsicWidth2 = drawable != null ? drawable.getIntrinsicWidth() : 0;
                int iM2560a = C1491f.m2560a(bottom, intrinsicWidth2, 2, itemView.getTop());
                int i13 = intrinsicWidth2 + iM2560a;
                if (f10 < 0) {
                    right = itemView.getRight() + ((int) f10) + c2349f.f7652h;
                    i11 = intrinsicWidth + right;
                } else {
                    int left = (itemView.getLeft() + ((int) f10)) - c2349f.f7652h;
                    int i14 = left - intrinsicWidth;
                    i11 = left;
                    right = i14;
                }
                if (drawable != null) {
                    drawable.setBounds(right, iM2560a, i11, i13);
                }
            } else if (drawable != null) {
                drawable.setBounds(0, 0, 0, 0);
            }
            if (drawable != null) {
                drawable.draw(c10);
            }
        }
        super.mo3724o(c10, recyclerView, viewHolder, f10, f11, i10, z10);
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: q */
    public final boolean mo3725q(RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder, RecyclerView.AbstractC9399D abstractC9399D) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(viewHolder, "viewHolder");
        return false;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: t */
    public final void mo3726t(RecyclerView.AbstractC9399D viewHolder, int i10) {
        Bundle bundleM4108g;
        C19981l.m26525g(viewHolder, "viewHolder");
        int iM13514c = viewHolder.m13514c();
        InterfaceC8239f interfaceC8239f = this.f7642d.f7645a;
        CollectionItemView itemAtIndex = interfaceC8239f != null ? interfaceC8239f.getItemAtIndex(viewHolder.m13514c()) : null;
        LibraryDetailsPageFragment libraryDetailsPageFragment = this.f7643e;
        if (i10 != 4) {
            C2806x c2806x = C19132a.f61314f;
            if ((c2806x == null || (bundleM4108g = c2806x.m4108g()) == null) ? false : bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION)) {
                if (itemAtIndex == null) {
                    return;
                }
                itemAtIndex.getTitle();
                itemAtIndex.getId();
                itemAtIndex.getPersistentId();
                libraryDetailsPageFragment.f45026U.m13534h(iM13514c);
                C18888c c18888c = libraryDetailsPageFragment.f45027V;
                EnumC13331b.m16909P(c18888c.m16067K(), itemAtIndex);
                C13606L0.m17227b(c18888c.f42898x, c18888c.m16067K(), itemAtIndex);
                return;
            }
            if (itemAtIndex == null) {
                return;
            }
            itemAtIndex.getTitle();
            itemAtIndex.getId();
            itemAtIndex.getPersistentId();
            libraryDetailsPageFragment.f45026U.m13534h(iM13514c);
            C18888c c18888c2 = libraryDetailsPageFragment.f45027V;
            EnumC13331b.m16910Q(c18888c2.m16067K(), itemAtIndex);
            BaseActivity context = c18888c2.m16067K();
            C1355a c1355a = c18888c2.f42898x;
            C13606L0 c13606l0 = C13606L0.f47246a;
            C19981l.m26525g(context, "context");
            C13606L0.m17208C(itemAtIndex, context, c1355a, 2, null);
            return;
        }
        if (itemAtIndex == null || itemAtIndex.getContentType() == 0 || itemAtIndex.isLoading() || (itemAtIndex.isDownloaded() && itemAtIndex.isInLibrary())) {
            if (itemAtIndex == null) {
                return;
            }
            itemAtIndex.getTitle();
            itemAtIndex.getId();
            itemAtIndex.getPersistentId();
            libraryDetailsPageFragment.f45026U.m13534h(iM13514c);
            C18888c c18888c3 = libraryDetailsPageFragment.f45027V;
            c18888c3.m16092v0(itemAtIndex, c18888c3.f42884H);
            return;
        }
        if (!itemAtIndex.isInLibrary()) {
            itemAtIndex.getTitle();
            itemAtIndex.getId();
            itemAtIndex.getPersistentId();
            libraryDetailsPageFragment.f45026U.m13534h(iM13514c);
            libraryDetailsPageFragment.f45027V.mo15847t(null, itemAtIndex);
            return;
        }
        if (itemAtIndex.isDownloaded()) {
            return;
        }
        itemAtIndex.getTitle();
        itemAtIndex.getId();
        itemAtIndex.getPersistentId();
        libraryDetailsPageFragment.f45026U.m13534h(iM13514c);
        libraryDetailsPageFragment.f45027V.mo15847t(null, itemAtIndex);
    }
}
