package com.apple.android.music.common.actionsheet.lyrics;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.C10632b1;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.C15353j;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.util.SortedSet;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p829q8.AbstractC22725xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B!\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;", "Ljava/util/SortedSet;", "", "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;", "mLineStateViewModel", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/common/R0;", "mViewCtrl", "<init>", "(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;Landroid/content/Context;Lcom/apple/android/music/common/R0;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "songInfo", "selectedLines", "buildModels", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/util/SortedSet;)V", "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;", "Landroid/content/Context;", "Lcom/apple/android/music/common/R0;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ShareLyricsEpoxyController extends Typed2EpoxyController<SongInfo.SongInfoNative, SortedSet<Integer>> {
    public static final int $stable = 8;
    private final Context mCtx;
    private ShareLyricsLineStateViewModel mLineStateViewModel;
    private final InterfaceC11571R0 mViewCtrl;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11698a implements InterfaceC10411b0<C10632b1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LyricsLine.LyricsLineNative f42255b;

        public C11698a(LyricsLine.LyricsLineNative lyricsLineNative) {
            this.f42255b = lyricsLineNative;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            final AbstractC22725xc abstractC22725xc = viewDataBinding instanceof AbstractC22725xc ? (AbstractC22725xc) viewDataBinding : null;
            if (abstractC22725xc != null) {
                final ShareLyricsEpoxyController shareLyricsEpoxyController = ShareLyricsEpoxyController.this;
                final LyricsLine.LyricsLineNative lyricsLineNative = this.f42255b;
                abstractC22725xc.f75569c0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.lyrics.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ShareLyricsEpoxyController shareLyricsEpoxyController2 = shareLyricsEpoxyController;
                        ShareLyricsLineStateViewModel shareLyricsLineStateViewModel = shareLyricsEpoxyController2.mLineStateViewModel;
                        LyricsLine.LyricsLineNative lyricsLineNative2 = lyricsLineNative;
                        EnumC13331b.m16923v(shareLyricsEpoxyController2.mCtx, ClickEvent.ClickTargetType.lyricLine, C19981l.m26521c(shareLyricsLineStateViewModel != null ? Boolean.valueOf(ShareLyricsLineStateViewModel.toggleSelectedLine$default(shareLyricsLineStateViewModel, lyricsLineNative2.getLineId(), abstractC22725xc.f75573g0, false, 4, null)) : null, Boolean.TRUE) ? ClickEvent.ClickActionType.SELECT : ClickEvent.ClickActionType.DESELECT, String.valueOf(lyricsLineNative2.getLineId()), null);
                    }
                });
            }
        }
    }

    public ShareLyricsEpoxyController(ShareLyricsLineStateViewModel shareLyricsLineStateViewModel, Context mCtx, InterfaceC11571R0 mViewCtrl) {
        C19981l.m26525g(mCtx, "mCtx");
        C19981l.m26525g(mViewCtrl, "mViewCtrl");
        this.mLineStateViewModel = shareLyricsLineStateViewModel;
        this.mCtx = mCtx;
        this.mViewCtrl = mViewCtrl;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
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
        C19981l.m26525g(songInfo2, "songInfo");
        C19981l.m26525g(selectedLines, "selectedLines");
        C15353j c15353j = new C15353j(songInfo2.getSections());
        int iM19236b = c15353j.m19236b();
        BagConfig bagConfigM3016b = C1787a.m3016b();
        int lyricsShareCharLimit = bagConfigM3016b != null ? bagConfigM3016b.getLyricsShareCharLimit() : C13449BR.frequencyTxt;
        int i15 = 0;
        int i16 = 0;
        while (i16 < iM19236b) {
            LyricsLine.LyricsLineNative lyricsLineNative = c15353j.m19235a(i16).get();
            C19981l.m26522d(lyricsLineNative);
            String strM15938a = C11700a.m15938a(lyricsLineNative);
            ShareLyricsLineStateViewModel shareLyricsLineStateViewModel = this.mLineStateViewModel;
            int iSumCharacterCount = (shareLyricsLineStateViewModel == null || selectedLines.isEmpty()) ? i15 : shareLyricsLineStateViewModel.sumCharacterCount(selectedLines.first(), selectedLines.last());
            Integer numValueOf = null;
            if (selectedLines.isEmpty()) {
                if (strM15938a != null) {
                    numValueOf = Integer.valueOf(strM15938a.length());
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
                C10632b1 c10632b1 = new C10632b1();
                C15353j c15353j2 = c15353j;
                i13 = iSumCharacterCount;
                i14 = iIntValue;
                c10632b1.m15235N(lyricsLineNative.getLineId(), String.valueOf(songInfo2.getAdamId()));
                c10632b1.m14991t();
                c10632b1.f39506y = strM15938a;
                if (i16 == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                c10632b1.m14991t();
                c10632b1.f39504l = z10;
                if (i16 == iM19236b - 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                c10632b1.m14991t();
                c10632b1.f39505x = z11;
                boolean zContains = selectedLines.contains(Integer.valueOf(lyricsLineNative.getLineId()));
                c10632b1.m14991t();
                c10632b1.f39497L = zContains;
                if (i14 + i13 <= lyricsShareCharLimit) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c10632b1.m14991t();
                c10632b1.f39496H = z12;
                c10632b1.m14991t();
                c10632b1.f39501U = i10;
                c10632b1.m14991t();
                c10632b1.f39502V = i17;
                c10632b1.m14991t();
                c10632b1.f39498M = i18;
                c10632b1.m14991t();
                c10632b1.f39499Q = dimension;
                c10632b1.m14991t();
                c10632b1.f39500T = dimension2;
                C11698a c11698a = new C11698a(lyricsLineNative);
                c10632b1.m14991t();
                c10632b1.f39503k = c11698a;
                add(c10632b1);
                i16++;
                songInfo2 = songInfo;
                iM19236b = iM19236b;
                c15353j = c15353j2;
                i15 = 0;
            }
            dimension2 = dimension;
            int i19 = i11;
            int i110 = i12;
            C10632b1 c10632b2 = new C10632b1();
            C15353j c15353j3 = c15353j;
            i13 = iSumCharacterCount;
            i14 = iIntValue;
            c10632b2.m15235N(lyricsLineNative.getLineId(), String.valueOf(songInfo2.getAdamId()));
            c10632b2.m14991t();
            c10632b2.f39506y = strM15938a;
            if (i16 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            c10632b2.m14991t();
            c10632b2.f39504l = z10;
            if (i16 == iM19236b - 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            c10632b2.m14991t();
            c10632b2.f39505x = z11;
            boolean zContains2 = selectedLines.contains(Integer.valueOf(lyricsLineNative.getLineId()));
            c10632b2.m14991t();
            c10632b2.f39497L = zContains2;
            if (i14 + i13 <= lyricsShareCharLimit) {
                z12 = true;
            } else {
                z12 = false;
            }
            c10632b2.m14991t();
            c10632b2.f39496H = z12;
            c10632b2.m14991t();
            c10632b2.f39501U = i10;
            c10632b2.m14991t();
            c10632b2.f39502V = i19;
            c10632b2.m14991t();
            c10632b2.f39498M = i110;
            c10632b2.m14991t();
            c10632b2.f39499Q = dimension;
            c10632b2.m14991t();
            c10632b2.f39500T = dimension2;
            C11698a c11698a2 = new C11698a(lyricsLineNative);
            c10632b2.m14991t();
            c10632b2.f39503k = c11698a2;
            add(c10632b2);
            i16++;
            songInfo2 = songInfo;
            iM19236b = iM19236b;
            c15353j = c15353j3;
            i15 = 0;
        }
    }
}
