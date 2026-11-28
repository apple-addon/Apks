package com.apple.android.music.player.queuefa;

import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.b0;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.v;
import p042bi.x;
import p100ea.d;
import p121fa.a;
import p121fa.b;
import p121fa.c;
import p121fa.e;
import p121fa.f;
import p121fa.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001c0\t¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010!\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020\u0017¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u001c\u00100\u001a\n /*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00104R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00108R\u0016\u0010 \u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00108R\u0016\u00109\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00108R#\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t028\u0006¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;", "Landroidx/lifecycle/b0;", "Lea/d;", "stringResource", "<init>", "(Lea/d;)V", "", "updateDataItems", "()V", "", "Lfa/e;", "queueItems", "Lcom/apple/android/music/player/e1;", "controller", "", "isRepeatOn", "Lfa/a;", "decorateQueueItems", "(Ljava/util/List;Lcom/apple/android/music/player/e1;Z)Ljava/util/List;", "items", "isAutoPlayOn", "addHeadersInEachSection", "(Ljava/util/List;ZZ)Ljava/util/List;", "", "type", "Lfa/c;", "getHeaderItemByType", "(I)Lfa/c;", "Lfa/d;", "updateHistory", "(Ljava/util/List;)V", "hasQueueSection", "hasMultipleContainers", "updateQueue", "(Ljava/util/List;Lcom/apple/android/music/player/e1;ZZZ)V", "", "title", "updateContinuePlayingSubtitle", "(Ljava/lang/String;)V", "repeatableSongsCount", "currentTrackNumber", "updateNumberOfMoreSongsTitle", "(ILjava/lang/Integer;)V", "containerTitle", "updateRepeatModeTitle", "(Ljava/lang/String;I)V", "Lea/d;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "historyItems", "Landroidx/lifecycle/MutableLiveData;", "continuePlayingSubtitle", "numberOfMoreSongsTitle", "repeatModeTitle", "Z", "numOfQueuedSongs", "I", "onlyHasAutoplayItems", "dataItems", "getDataItems", "()Landroidx/lifecycle/MutableLiveData;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlayerQueueViewModel extends b0 {
    public static final int $stable = 8;
    private final String TAG;
    private final MutableLiveData<String> continuePlayingSubtitle;
    private final MutableLiveData<List<a>> dataItems;
    private boolean hasMultipleContainers;
    private boolean hasQueueSection;
    private final MutableLiveData<List<a>> historyItems;
    private int numOfQueuedSongs;
    private final MutableLiveData<String> numberOfMoreSongsTitle;
    private boolean onlyHasAutoplayItems;
    private final MutableLiveData<List<a>> queueItems;
    private final MutableLiveData<String> repeatModeTitle;
    private final d stringResource;

    public NewPlayerQueueViewModel(d stringResource) {
        l.g(stringResource, "stringResource");
        this.stringResource = stringResource;
        this.TAG = "NewPlayerQueueViewModel";
        x xVar = x.f36258a;
        this.historyItems = new MutableLiveData<>(xVar);
        this.continuePlayingSubtitle = new MutableLiveData<>();
        this.numberOfMoreSongsTitle = new MutableLiveData<>();
        this.repeatModeTitle = new MutableLiveData<>();
        this.queueItems = new MutableLiveData<>(xVar);
        this.dataItems = new MutableLiveData<>();
    }

    private final List<a> addHeadersInEachSection(List<e> items, boolean isRepeatOn, boolean isAutoPlayOn) {
        int i10 = 0;
        this.numOfQueuedSongs = 0;
        if (items.isEmpty()) {
            return x.f36258a;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = ((e) v.b0(items)).f58061a;
        if (i11 == 9) {
            arrayList.add(getHeaderItemByType(7));
            this.onlyHasAutoplayItems = true;
        } else {
            arrayList.add(getHeaderItemByType(i11));
            this.onlyHasAutoplayItems = false;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i10 < items.size()) {
            e eVar = items.get(i10);
            if (eVar.f58061a == i11) {
                arrayList2.add(eVar);
                i10++;
            } else {
                arrayList.addAll(arrayList2);
                if (i11 == 4) {
                    this.numOfQueuedSongs = arrayList2.size();
                }
                arrayList2.clear();
                i11 = eVar.f58061a;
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
            arrayList.add(new g(this.repeatModeTitle));
        }
        if (!isAutoPlayOn && !isRepeatOn) {
            arrayList.add(new f(this.numberOfMoreSongsTitle));
        }
        return arrayList;
    }

    private final List<a> decorateQueueItems(List<e> queueItems, e1 controller, boolean isRepeatOn) {
        Y0 y10 = controller.f46401V;
        boolean z10 = y10.f46293H != 0;
        boolean z11 = y10.f46294L == 2;
        List<e> listSubList = queueItems.subList(1, queueItems.size());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSubList) {
            Bundle bundle = ((e) obj).f58065b.f86992d.f87167J;
            if (((bundle != null ? bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK, false) : false) && z10) ? false : true) {
                arrayList.add(obj);
            }
        }
        return addHeadersInEachSection(arrayList, isRepeatOn, z11);
    }

    private final c getHeaderItemByType(int type) throws Exception {
        if (type == 4) {
            return new c(3, 2);
        }
        if (type == 7) {
            return new b(this.continuePlayingSubtitle);
        }
        if (type == 9) {
            return new c(8, 4);
        }
        throw new Exception();
    }

    private final void updateDataItems() {
        ArrayList arrayList = new ArrayList();
        List<a> value = this.historyItems.getValue();
        List<a> list = x.f36258a;
        arrayList.addAll(value != null ? value : list);
        List<a> value2 = this.queueItems.getValue();
        if (value2 == null || value2.isEmpty()) {
            arrayList.add(new a(11));
        } else {
            List<a> value3 = this.queueItems.getValue();
            if (value3 != null) {
                list = value3;
            }
            arrayList.addAll(list);
        }
        this.dataItems.setValue(arrayList);
    }

    public final MutableLiveData<List<a>> getDataItems() {
        return this.dataItems;
    }

    public final void updateContinuePlayingSubtitle(String title) {
        if (this.onlyHasAutoplayItems) {
            this.continuePlayingSubtitle.setValue(this.stringResource.b());
        } else if (title == null || title.length() == 0) {
            this.continuePlayingSubtitle.setValue("");
        } else {
            this.continuePlayingSubtitle.setValue(this.stringResource.a(title));
        }
    }

    public final void updateHistory(List<p121fa.d> items) {
        l.g(items, "items");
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
        this.numberOfMoreSongsTitle.setValue(this.stringResource.e(iIntValue - 99));
    }

    public final void updateQueue(List<e> items, e1 controller, boolean isRepeatOn, boolean hasQueueSection, boolean hasMultipleContainers) {
        l.g(items, "items");
        l.g(controller, "controller");
        this.hasQueueSection = hasQueueSection;
        this.hasMultipleContainers = hasMultipleContainers;
        this.queueItems.setValue(decorateQueueItems(items, controller, isRepeatOn));
        updateDataItems();
    }

    public final void updateRepeatModeTitle(String containerTitle, int repeatableSongsCount) {
        this.repeatModeTitle.setValue(this.stringResource.d(this.hasQueueSection, this.hasMultipleContainers, containerTitle, repeatableSongsCount, this.numOfQueuedSongs));
    }
}
