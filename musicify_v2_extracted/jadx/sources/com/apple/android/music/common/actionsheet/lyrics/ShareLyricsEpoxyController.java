package com.apple.android.music.common.actionsheet.lyrics;

import H.C1151a;
import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.airbnb.epoxy.b0;
import com.apple.android.music.C3254b1;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.util.SortedSet;
import kotlin.Metadata;
import p338q8.AbstractC6200xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B!\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;", "Ljava/util/SortedSet;", "", "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;", "mLineStateViewModel", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/common/R0;", "mViewCtrl", "<init>", "(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;Landroid/content/Context;Lcom/apple/android/music/common/R0;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "songInfo", "selectedLines", "buildModels", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/util/SortedSet;)V", "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;", "Landroid/content/Context;", "Lcom/apple/android/music/common/R0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareLyricsEpoxyController extends Typed2EpoxyController<SongInfo.SongInfoNative, SortedSet<Integer>> {
    public static final int $stable = 8;
    private final Context mCtx;
    private ShareLyricsLineStateViewModel mLineStateViewModel;
    private final R0 mViewCtrl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b0<C3254b1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LyricsLine.LyricsLineNative f41063b;

        public a(LyricsLine.LyricsLineNative lyricsLineNative) {
            this.f41063b = lyricsLineNative;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            final AbstractC6200xc abstractC6200xc = viewDataBinding instanceof AbstractC6200xc ? (AbstractC6200xc) viewDataBinding : null;
            if (abstractC6200xc != null) {
                final ShareLyricsEpoxyController shareLyricsEpoxyController = ShareLyricsEpoxyController.this;
                final LyricsLine.LyricsLineNative lyricsLineNative = this.f41063b;
                abstractC6200xc.f73861c0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.lyrics.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ShareLyricsEpoxyController shareLyricsEpoxyController2 = shareLyricsEpoxyController;
                        ShareLyricsLineStateViewModel shareLyricsLineStateViewModel = shareLyricsEpoxyController2.mLineStateViewModel;
                        LyricsLine.LyricsLineNative lyricsLineNative2 = lyricsLineNative;
                        com.apple.android.music.metrics.b.v(shareLyricsEpoxyController2.mCtx, ClickEvent.ClickTargetType.lyricLine, kotlin.jvm.internal.l.c(shareLyricsLineStateViewModel != null ? Boolean.valueOf(ShareLyricsLineStateViewModel.toggleSelectedLine$default(shareLyricsLineStateViewModel, lyricsLineNative2.getLineId(), abstractC6200xc.f73865g0, false, 4, null)) : null, Boolean.TRUE) ? ClickEvent.ClickActionType.SELECT : ClickEvent.ClickActionType.DESELECT, String.valueOf(lyricsLineNative2.getLineId()), null);
                    }
                });
            }
        }
    }

    public ShareLyricsEpoxyController(ShareLyricsLineStateViewModel shareLyricsLineStateViewModel, Context mCtx, R0 mViewCtrl) {
        kotlin.jvm.internal.l.g(mCtx, "mCtx");
        kotlin.jvm.internal.l.g(mViewCtrl, "mViewCtrl");
        this.mLineStateViewModel = shareLyricsLineStateViewModel;
        this.mCtx = mCtx;
        this.mViewCtrl = mViewCtrl;
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x019c  */
    /* JADX WARN: Code duplicated, block: B:60:0x019e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public void buildModels(SongInfo.SongInfoNative songInfo, SortedSet<Integer> selectedLines) {
        float dimension;
        int i10;
        int i11;
        int i12;
        float dimension2;
        int i13;
        int i14;
        boolean z10;
        boolean z11;
        boolean z12;
        SongInfo.SongInfoNative songInfo2 = songInfo;
        kotlin.jvm.internal.l.g(songInfo2, "songInfo");
        kotlin.jvm.internal.l.g(selectedLines, "selectedLines");
        com.apple.android.music.ttml.j jVar = new com.apple.android.music.ttml.j(songInfo2.getSections());
        int iB = jVar.b();
        BagConfig bagConfigB = C1151a.b();
        int lyricsShareCharLimit = bagConfigB != null ? bagConfigB.getLyricsShareCharLimit() : BR.frequencyTxt;
        int i15 = 0;
        int i16 = 0;
        while (i16 < iB) {
            LyricsLine.LyricsLineNative lyricsLineNative = jVar.a(i16).get();
            kotlin.jvm.internal.l.d(lyricsLineNative);
            String strA = com.apple.android.music.common.actionsheet.lyrics.a.a(lyricsLineNative);
            ShareLyricsLineStateViewModel shareLyricsLineStateViewModel = this.mLineStateViewModel;
            int iSumCharacterCount = (shareLyricsLineStateViewModel == null || selectedLines.isEmpty()) ? i15 : shareLyricsLineStateViewModel.sumCharacterCount(selectedLines.first(), selectedLines.last());
            Integer numValueOf = null;
            if (selectedLines.isEmpty()) {
                if (strA != null) {
                    numValueOf = Integer.valueOf(strA.length());
                }
            } else if (i16 < selectedLines.first().intValue()) {
                ShareLyricsLineStateViewModel shareLyricsLineStateViewModel2 = this.mLineStateViewModel;
                if (shareLyricsLineStateViewModel2 != null) {
                    numValueOf = Integer.valueOf(shareLyricsLineStateViewModel2.sumCharacterCount(Integer.valueOf(i16), Integer.valueOf(selectedLines.first().intValue() - 1)));
                }
            } else if (i16 > selectedLines.last().intValue()) {
                ShareLyricsLineStateViewModel shareLyricsLineStateViewModel3 = this.mLineStateViewModel;
                if (shareLyricsLineStateViewModel3 != null) {
                    numValueOf = Integer.valueOf(shareLyricsLineStateViewModel3.sumCharacterCount(Integer.valueOf(selectedLines.last().intValue() + 1), Integer.valueOf(i16)));
                }
            } else {
                numValueOf = Integer.valueOf(i15);
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : i15;
            if (selectedLines.isEmpty() || selectedLines.size() == 1 || !selectedLines.contains(Integer.valueOf(i16))) {
                dimension = this.mCtx.getResources().getDimension(R.dimen.share_lyrics_line_shadow_corner_radius);
                i10 = R.drawable.share_lyrics_line_mask_single;
                i11 = R.drawable.share_lyrics_line_outline;
                i12 = R.style.ShapeAppearanceOverlay_ShareLyricsLineShadow;
            } else {
                Integer numFirst = selectedLines.first();
                if (numFirst != null && numFirst.intValue() == i16) {
                    dimension = this.mCtx.getResources().getDimension(R.dimen.share_lyrics_line_shadow_corner_radius);
                    dimension2 = this.mCtx.getResources().getDimension(R.dimen.share_lyrics_line_selection_shadow_corner_radius);
                    i10 = R.drawable.share_lyrics_line_mask_selection_top;
                    i11 = R.drawable.share_lyrics_line_selection_outline_top;
                    i12 = R.style.ShapeAppearanceOverlay_ShareLyricsLineSelectionShadowTop;
                } else {
                    Integer numLast = selectedLines.last();
                    if (numLast != null && numLast.intValue() == i16) {
                        dimension = this.mCtx.getResources().getDimension(R.dimen.share_lyrics_line_selection_shadow_corner_radius);
                        dimension2 = this.mCtx.getResources().getDimension(R.dimen.share_lyrics_line_shadow_corner_radius);
                        i10 = R.drawable.share_lyrics_line_mask_selection_bottom;
                        i11 = R.drawable.share_lyrics_line_selection_outline_bottom;
                        i12 = R.style.ShapeAppearanceOverlay_ShareLyricsLineSelectionShadowBottom;
                    } else {
                        dimension = this.mCtx.getResources().getDimension(R.dimen.share_lyrics_line_selection_shadow_corner_radius);
                        i10 = R.drawable.share_lyrics_line_mask_selection_middle;
                        i11 = R.drawable.share_lyrics_line_selection_outline_middle;
                        i12 = R.style.ShapeAppearanceOverlay_ShareLyricsLineSelectionShadowMiddle;
                    }
                }
                int i17 = i11;
                int i18 = i12;
                C3254b1 c3254b1 = new C3254b1();
                com.apple.android.music.ttml.j jVar2 = jVar;
                i13 = iSumCharacterCount;
                i14 = iIntValue;
                c3254b1.N(lyricsLineNative.getLineId(), String.valueOf(songInfo2.getAdamId()));
                c3254b1.t();
                c3254b1.f38341y = strA;
                if (i16 == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                c3254b1.t();
                c3254b1.l = z10;
                if (i16 == iB - 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                c3254b1.t();
                c3254b1.f38340x = z11;
                boolean zContains = selectedLines.contains(Integer.valueOf(lyricsLineNative.getLineId()));
                c3254b1.t();
                c3254b1.f38333L = zContains;
                if (i14 + i13 <= lyricsShareCharLimit) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c3254b1.t();
                c3254b1.f38332H = z12;
                c3254b1.t();
                c3254b1.f38337U = i10;
                c3254b1.t();
                c3254b1.f38338V = i17;
                c3254b1.t();
                c3254b1.f38334M = i18;
                c3254b1.t();
                c3254b1.f38335Q = dimension;
                c3254b1.t();
                c3254b1.f38336T = dimension2;
                a aVar = new a(lyricsLineNative);
                c3254b1.t();
                c3254b1.f38339k = aVar;
                add(c3254b1);
                i16++;
                songInfo2 = songInfo;
                iB = iB;
                jVar = jVar2;
                i15 = 0;
            }
            dimension2 = dimension;
            int i19 = i11;
            int i110 = i12;
            C3254b1 c3254b2 = new C3254b1();
            com.apple.android.music.ttml.j jVar3 = jVar;
            i13 = iSumCharacterCount;
            i14 = iIntValue;
            c3254b2.N(lyricsLineNative.getLineId(), String.valueOf(songInfo2.getAdamId()));
            c3254b2.t();
            c3254b2.f38341y = strA;
            if (i16 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            c3254b2.t();
            c3254b2.l = z10;
            if (i16 == iB - 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            c3254b2.t();
            c3254b2.f38340x = z11;
            boolean zContains2 = selectedLines.contains(Integer.valueOf(lyricsLineNative.getLineId()));
            c3254b2.t();
            c3254b2.f38333L = zContains2;
            if (i14 + i13 <= lyricsShareCharLimit) {
                z12 = true;
            } else {
                z12 = false;
            }
            c3254b2.t();
            c3254b2.f38332H = z12;
            c3254b2.t();
            c3254b2.f38337U = i10;
            c3254b2.t();
            c3254b2.f38338V = i19;
            c3254b2.t();
            c3254b2.f38334M = i110;
            c3254b2.t();
            c3254b2.f38335Q = dimension;
            c3254b2.t();
            c3254b2.f38336T = dimension2;
            a aVar2 = new a(lyricsLineNative);
            c3254b2.t();
            c3254b2.f38339k = aVar2;
            add(c3254b2);
            i16++;
            songInfo2 = songInfo;
            iB = iB;
            jVar = jVar3;
            i15 = 0;
        }
    }
}
