package com.apple.android.music.player.queuefa;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.MutableLiveData;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p620ea.InterfaceC18264d;
import p639fa.C18431a;
import p639fa.C18432b;
import p639fa.C18433c;
import p639fa.C18434d;
import p639fa.C18435e;
import p639fa.C18436f;
import p639fa.C18437g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001c0\t¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010!\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020\u0017¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u001c\u00100\u001a\n /*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00104R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00108R\u0016\u0010 \u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00108R\u0016\u00109\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00108R#\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t028\u0006¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\b=\u0010>¨\u0006?"}, m26487d2 = {"Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;", "Landroidx/lifecycle/b0;", "Lea/d;", "stringResource", "<init>", "(Lea/d;)V", "", "updateDataItems", "()V", "", "Lfa/e;", "queueItems", "Lcom/apple/android/music/player/e1;", "controller", "", "isRepeatOn", "Lfa/a;", "decorateQueueItems", "(Ljava/util/List;Lcom/apple/android/music/player/e1;Z)Ljava/util/List;", "items", "isAutoPlayOn", "addHeadersInEachSection", "(Ljava/util/List;ZZ)Ljava/util/List;", "", "type", "Lfa/c;", "getHeaderItemByType", "(I)Lfa/c;", "Lfa/d;", "updateHistory", "(Ljava/util/List;)V", "hasQueueSection", "hasMultipleContainers", "updateQueue", "(Ljava/util/List;Lcom/apple/android/music/player/e1;ZZZ)V", "", "title", "updateContinuePlayingSubtitle", "(Ljava/lang/String;)V", "repeatableSongsCount", "currentTrackNumber", "updateNumberOfMoreSongsTitle", "(ILjava/lang/Integer;)V", "containerTitle", "updateRepeatModeTitle", "(Ljava/lang/String;I)V", "Lea/d;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "historyItems", "Landroidx/lifecycle/MutableLiveData;", "continuePlayingSubtitle", "numberOfMoreSongsTitle", "repeatModeTitle", "Z", "numOfQueuedSongs", "I", "onlyHasAutoplayItems", "dataItems", "getDataItems", "()Landroidx/lifecycle/MutableLiveData;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NewPlayerQueueViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final String TAG;
    private final MutableLiveData<String> continuePlayingSubtitle;
    private final MutableLiveData<List<C18431a>> dataItems;
    private boolean hasMultipleContainers;
    private boolean hasQueueSection;
    private final MutableLiveData<List<C18431a>> historyItems;
    private int numOfQueuedSongs;
    private final MutableLiveData<String> numberOfMoreSongsTitle;
    private boolean onlyHasAutoplayItems;
    private final MutableLiveData<List<C18431a>> queueItems;
    private final MutableLiveData<String> repeatModeTitle;
    private final InterfaceC18264d stringResource;

    public NewPlayerQueueViewModel(InterfaceC18264d stringResource) {
        C19981l.m26525g(stringResource, "stringResource");
        this.stringResource = stringResource;
        this.TAG = "NewPlayerQueueViewModel";
        C10085x c10085x = C10085x.f36819a;
        this.historyItems = new MutableLiveData<>(c10085x);
        this.continuePlayingSubtitle = new MutableLiveData<>();
        this.numberOfMoreSongsTitle = new MutableLiveData<>();
        this.repeatModeTitle = new MutableLiveData<>();
        this.queueItems = new MutableLiveData<>(c10085x);
        this.dataItems = new MutableLiveData<>();
    }

    private final List<C18431a> addHeadersInEachSection(List<C18435e> items, boolean isRepeatOn, boolean isAutoPlayOn) {
        int i10 = 0;
        this.numOfQueuedSongs = 0;
        if (items.isEmpty()) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = ((C18435e) C10083v.m14446b0(items)).f59606a;
        if (i11 == 9) {
            arrayList.add(getHeaderItemByType(7));
            this.onlyHasAutoplayItems = true;
        } else {
            arrayList.add(getHeaderItemByType(i11));
            this.onlyHasAutoplayItems = false;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i10 < items.size()) {
            C18435e c18435e = items.get(i10);
            if (c18435e.f59606a == i11) {
                arrayList2.add(c18435e);
                i10++;
            } else {
                arrayList.addAll(arrayList2);
                if (i11 == 4) {
                    this.numOfQueuedSongs = arrayList2.size();
                }
                arrayList2.clear();
                i11 = c18435e.f59606a;
                arrayList.add(getHeaderItemByType(i11));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.addAll(arrayList2);
            if (i11 == 4) {
                this.numOfQueuedSongs = arrayList2.size();
            }
        }
        if (isRepeatOn) {
            arrayList.add(new C18437g(this.repeatModeTitle));
        }
        if (!isAutoPlayOn && !isRepeatOn) {
            arrayList.add(new C18436f(this.numberOfMoreSongsTitle));
        }
        return arrayList;
    }

    private final List<C18431a> decorateQueueItems(List<C18435e> queueItems, C13655e1 controller, boolean isRepeatOn) {
        C13638Y0 c13638y0 = controller.f47672V;
        boolean z10 = c13638y0.f47563H != 0;
        boolean z11 = c13638y0.f47564L == 2;
        List<C18435e> listSubList = queueItems.subList(1, queueItems.size());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSubList) {
            Bundle bundle = ((C18435e) obj).f59610b.f88928d.f89108J;
            if (((bundle != null ? bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK, false) : false) && z10) ? false : true) {
                arrayList.add(obj);
            }
        }
        return addHeadersInEachSection(arrayList, isRepeatOn, z11);
    }

    private final C18433c getHeaderItemByType(int type) throws Exception {
        if (type == 4) {
            return new C18433c(3, 2);
        }
        if (type == 7) {
            return new C18432b(this.continuePlayingSubtitle);
        }
        if (type == 9) {
            return new C18433c(8, 4);
        }
        throw new Exception();
    }

    private final void updateDataItems() {
        ArrayList arrayList = new ArrayList();
        List<C18431a> value = this.historyItems.getValue();
        List<C18431a> list = C10085x.f36819a;
        arrayList.addAll(value != null ? value : list);
        List<C18431a> value2 = this.queueItems.getValue();
        if (value2 == null || value2.isEmpty()) {
            arrayList.add(new C18431a(11));
        } else {
            List<C18431a> value3 = this.queueItems.getValue();
            if (value3 != null) {
                list = value3;
            }
            arrayList.addAll(list);
        }
        this.dataItems.setValue(arrayList);
    }

    public final MutableLiveData<List<C18431a>> getDataItems() {
        return this.dataItems;
    }

    public final void updateContinuePlayingSubtitle(String title) {
        if (this.onlyHasAutoplayItems) {
            this.continuePlayingSubtitle.setValue(this.stringResource.mo5519b());
        } else if (title == null || title.length() == 0) {
            this.continuePlayingSubtitle.setValue("");
        } else {
            this.continuePlayingSubtitle.setValue(this.stringResource.mo5518a(title));
        }
    }

    public final void updateHistory(List<C18434d> items) {
        C19981l.m26525g(items, "items");
        this.historyItems.setValue(items);
        updateDataItems();
    }

    public final void updateNumberOfMoreSongsTitle(int repeatableSongsCount, Integer currentTrackNumber) {
        if (currentTrackNumber == null) {
            this.numberOfMoreSongsTitle.setValue("");
            return;
        }
        int iIntValue = repeatableSongsCount - currentTrackNumber.intValue();
        if (iIntValue + 1 <= 100) {
            this.numberOfMoreSongsTitle.setValue("");
            return;
        }
        this.numberOfMoreSongsTitle.setValue(this.stringResource.mo5521e(iIntValue - 99));
    }

    public final void updateQueue(List<C18435e> items, C13655e1 controller, boolean isRepeatOn, boolean hasQueueSection, boolean hasMultipleContainers) {
        C19981l.m26525g(items, "items");
        C19981l.m26525g(controller, "controller");
        this.hasQueueSection = hasQueueSection;
        this.hasMultipleContainers = hasMultipleContainers;
        this.queueItems.setValue(decorateQueueItems(items, controller, isRepeatOn));
        updateDataItems();
    }

    public final void updateRepeatModeTitle(String containerTitle, int repeatableSongsCount) {
        this.repeatModeTitle.setValue(this.stringResource.mo5520d(this.hasQueueSection, this.hasMultipleContainers, containerTitle, repeatableSongsCount, this.numOfQueuedSongs));
    }
}
