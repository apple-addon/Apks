package com.apple.android.music.common.actionsheet.lyrics;

import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import bi.C10076o;
import bi.C10080s;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.player.viewmodel.C13898a;
import com.apple.android.music.ttml.C15353j;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00120\u00110\n¢\u0006\u0004\b\u0015\u0010\rJ\u0019\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\n¢\u0006\u0004\b\u0018\u0010\rJ\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u00172\b\u0010&\u001a\u0004\u0018\u00010\u00172\b\u0010'\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b(\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00170*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R,\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00120\u00110/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "clearState", "()V", "onCleared", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;", "getSongInfoLiveResult", "()Landroidx/lifecycle/H;", "songInfoPtr", "setSongInfo", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V", "Lcom/apple/android/music/player/viewmodel/a;", "Lcom/apple/android/music/common/T0;", "Lkotlin/Function0;", "", "getInteractionLiveResult", "Ljava/util/SortedSet;", "", "getLiveSelectedLines", "getSelectedLyricLines", "()Ljava/util/SortedSet;", "lineId", "", "canAddToSelection", "notifyObservers", "toggleSelectedLine", "(IZZ)Z", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;", "songInfo", "initialSelectedLine", "buildCharacterCounts", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/lang/Integer;)V", Constants.MessagePayloadKeys.FROM, "to", "sumCharacterCount", "(Ljava/lang/Integer;Ljava/lang/Integer;)I", "", "mCharCounts", "Ljava/util/List;", "mSelectedLines", "Ljava/util/SortedSet;", "Landroidx/lifecycle/MutableLiveData;", "mLiveSelectedLines", "Landroidx/lifecycle/MutableLiveData;", "mLiveResult", "mLiveSongInfo", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ShareLyricsLineStateViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ShareLyricsLineStateViewModel";
    private final List<Integer> mCharCounts;
    private final MutableLiveData<C13898a<C11590T0<InterfaceC21222a<Object>>>> mLiveResult;
    private final MutableLiveData<SortedSet<Integer>> mLiveSelectedLines;
    private final MutableLiveData<SongInfo.SongInfoPtr> mLiveSongInfo;
    private final SortedSet<Integer> mSelectedLines;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareLyricsLineStateViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.mCharCounts = new ArrayList();
        TreeSet treeSet = new TreeSet();
        C10075n.m14374h0(new Integer[0], treeSet);
        this.mSelectedLines = treeSet;
        this.mLiveSelectedLines = new MutableLiveData<>(treeSet);
        this.mLiveResult = new MutableLiveData<>();
        this.mLiveSongInfo = new MutableLiveData<>();
    }

    private final void clearState() {
        this.mCharCounts.clear();
        this.mSelectedLines.clear();
        this.mLiveSelectedLines.setValue(this.mSelectedLines);
        this.mLiveSongInfo.setValue(null);
    }

    public static /* synthetic */ boolean toggleSelectedLine$default(ShareLyricsLineStateViewModel shareLyricsLineStateViewModel, int i10, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return shareLyricsLineStateViewModel.toggleSelectedLine(i10, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean toggleSelectedLine$lambda$0(int i10, Integer num) {
        return num == null || num.intValue() != i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toggleSelectedLine$lambda$1(ShareLyricsLineStateViewModel shareLyricsLineStateViewModel, int i10) {
        shareLyricsLineStateViewModel.mSelectedLines.clear();
        shareLyricsLineStateViewModel.mSelectedLines.add(Integer.valueOf(i10));
        shareLyricsLineStateViewModel.mLiveSelectedLines.postValue(shareLyricsLineStateViewModel.mSelectedLines);
        return Unit.f64582a;
    }

    public final void buildCharacterCounts(SongInfo.SongInfoNative songInfo, Integer initialSelectedLine) {
        C19981l.m26525g(songInfo, "songInfo");
        this.mCharCounts.clear();
        C15353j c15353j = new C15353j(songInfo.getSections());
        int iM19236b = c15353j.m19236b();
        this.mCharCounts.add(0);
        for (int i10 = 0; i10 < iM19236b; i10++) {
            LyricsLine.LyricsLineNative lyricsLineNative = c15353j.m19235a(i10).get();
            C19981l.m26522d(lyricsLineNative);
            String strM15938a = C11700a.m15938a(lyricsLineNative);
            List<Integer> list = this.mCharCounts;
            list.add(Integer.valueOf(list.get(i10).intValue() + (strM15938a != null ? strM15938a.length() : 0)));
        }
        if (initialSelectedLine != null) {
            toggleSelectedLine(initialSelectedLine.intValue(), true, false);
        }
    }

    public final AbstractC9138H<C13898a<C11590T0<InterfaceC21222a<Object>>>> getInteractionLiveResult() {
        return this.mLiveResult;
    }

    public final AbstractC9138H<SortedSet<Integer>> getLiveSelectedLines() {
        return this.mLiveSelectedLines;
    }

    public final SortedSet<Integer> getSelectedLyricLines() {
        return this.mSelectedLines;
    }

    public final AbstractC9138H<SongInfo.SongInfoPtr> getSongInfoLiveResult() {
        return this.mLiveSongInfo;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        clearState();
    }

    public final void setSongInfo(SongInfo.SongInfoPtr songInfoPtr) {
        C19981l.m26525g(songInfoPtr, "songInfoPtr");
        this.mLiveSongInfo.setValue(songInfoPtr);
    }

    public final int sumCharacterCount(Integer from, Integer to) {
        int iM14389s = 0;
        int iIntValue = ((from != null ? from.intValue() : 0) < 0 || from == null) ? 0 : from.intValue();
        if (iIntValue > C10076o.m14389s(this.mCharCounts)) {
            iIntValue = C10076o.m14389s(this.mCharCounts);
        }
        if ((to != null ? to.intValue() : 0) >= 0 && to != null) {
            iM14389s = to.intValue();
        }
        if (iM14389s > C10076o.m14389s(this.mCharCounts)) {
            iM14389s = C10076o.m14389s(this.mCharCounts);
        }
        if (iIntValue <= iM14389s) {
            int i10 = iM14389s;
            iM14389s = iIntValue;
            iIntValue = i10;
        }
        List<Integer> list = this.mCharCounts;
        return list.get(Math.min(iIntValue + 1, C10076o.m14389s(list))).intValue() - this.mCharCounts.get(iM14389s).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bd  */
    public final boolean toggleSelectedLine(final int lineId, boolean canAddToSelection, boolean notifyObservers) {
        boolean z10 = false;
        if (this.mSelectedLines.contains(Integer.valueOf(lineId))) {
            if (this.mSelectedLines.size() == 1) {
                this.mSelectedLines.remove(Integer.valueOf(lineId));
            } else {
                C10080s.m14406J(this.mSelectedLines, new InterfaceC21233l() { // from class: com.apple.android.music.common.actionsheet.lyrics.n
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ShareLyricsLineStateViewModel.toggleSelectedLine$lambda$0(lineId, (Integer) obj));
                    }
                });
            }
            if (notifyObservers) {
                this.mLiveSelectedLines.setValue(this.mSelectedLines);
            }
            return z10;
        }
        if (this.mSelectedLines.isEmpty()) {
            this.mSelectedLines.add(Integer.valueOf(lineId));
        } else if (canAddToSelection) {
            int iIntValue = lineId < this.mSelectedLines.first().intValue() ? lineId : this.mSelectedLines.last().intValue() + 1;
            if (lineId < this.mSelectedLines.first().intValue()) {
                lineId = this.mSelectedLines.first().intValue() - 1;
            }
            if (iIntValue <= lineId) {
                while (true) {
                    this.mSelectedLines.add(Integer.valueOf(iIntValue));
                    if (iIntValue == lineId) {
                        break;
                    }
                    iIntValue++;
                }
            }
        } else {
            InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.android.music.common.actionsheet.lyrics.o
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return ShareLyricsLineStateViewModel.toggleSelectedLine$lambda$1(this.f42285a, lineId);
                }
            };
            if (this.mSelectedLines.size() > 1) {
                this.mLiveResult.setValue(new C13898a<>(new C11590T0(EnumC11592U0.CONFIRMATION_REQUIRED, interfaceC21222a, null)));
                return false;
            }
            this.mSelectedLines.clear();
            this.mSelectedLines.add(Integer.valueOf(lineId));
        }
        z10 = true;
        if (notifyObservers) {
            this.mLiveSelectedLines.setValue(this.mSelectedLines);
        }
        return z10;
    }
}
