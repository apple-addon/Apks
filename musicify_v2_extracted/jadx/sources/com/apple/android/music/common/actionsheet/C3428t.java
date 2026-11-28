package com.apple.android.music.common.actionsheet;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.Concert;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Ticket;
import com.apple.android.music.playback.SleepTimer;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3428t extends Z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f41114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CollectionItemView f41115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<C> f41116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<C> f41117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public A[] f41118e;

    public C3428t(Context context, CollectionItemView collectionItemView, List<C> list, List<C> list2) {
        this.f41114a = context;
        this.f41115b = collectionItemView;
        this.f41116c = list;
        this.f41117d = list2;
    }

    public final CommonHeaderCollectionItem a(Context context, C c10, CollectionItemView collectionItemView) {
        Ticket[] tickets;
        Ticket[] tickets2;
        int radioLikeState;
        if (!(c10 instanceof A)) {
            if (!(c10 instanceof D)) {
                return null;
            }
            D d10 = (D) c10;
            CollectionItemView collectionItemView2 = d10.f40772a;
            Ticket ticket = (!(collectionItemView2 instanceof Concert) || (tickets = ((Concert) collectionItemView2).getTickets()) == null) ? null : (Ticket) p042bi.n.W(d10.f40773b, tickets);
            CommonHeaderCollectionItem commonHeaderCollectionItem = new CommonHeaderCollectionItem(ticket != null ? ticket.getVendor() : null, null);
            commonHeaderCollectionItem.setShowCheckmark(false);
            commonHeaderCollectionItem.setShowArrowUpForward(true);
            return commonHeaderCollectionItem;
        }
        A a10 = (A) c10;
        int i10 = a10.titleResourceId;
        Context context2 = this.f41114a;
        String string = context2.getString(i10);
        if (a10 == A.SLEEP_TIMER && SleepTimer.getInstance(AppleMusicApplication.f37873Q).isSleepTimerSet()) {
            SleepTimer.Companion companion = SleepTimer.INSTANCE;
            Long value = companion.getOnTickLiveData().getValue();
            if (value != null) {
                string = Bj.a.e(context2, (int) (value.longValue() / 1000));
            } else {
                Pair<Integer, Integer> value2 = companion.getOnPlayerQueueLiveData().getValue();
                if (value2 != null) {
                    Integer second = value2.getSecond();
                    string = context2.getResources().getQuantityString(R.plurals.sleep_timer_turn_off_tracks, second.intValue(), second);
                }
            }
        }
        CommonHeaderCollectionItem commonHeaderCollectionItem2 = new CommonHeaderCollectionItem(string, context.getDrawable(a10.iconResourceId));
        commonHeaderCollectionItem2.setShowCheckmark((collectionItemView instanceof PlaybackItem) && (((radioLikeState = ((PlaybackItem) collectionItemView).getRadioLikeState()) == 1 && a10 == A.PLAY_MORE_LIKE_THIS) || (radioLikeState == 2 && a10 == A.PLAY_LESS_LIKE_THIS)));
        if (a10 == A.GET_TICKETS_CONCERT_TITLE) {
            commonHeaderCollectionItem2.setSubmenuExpanded(true);
            commonHeaderCollectionItem2.setShowChevronIcon(true);
        }
        if (a10 == A.GET_TICKETS_CONCERT && (collectionItemView instanceof Concert) && (tickets2 = ((Concert) collectionItemView).getTickets()) != null && tickets2.length != 0) {
            if (tickets2.length == 1) {
                commonHeaderCollectionItem2.setShowArrowUpForward(true);
                commonHeaderCollectionItem2.setSubmenuItemSubTitle(tickets2[0].getVendor());
            } else {
                commonHeaderCollectionItem2.setShowChevronIcon(true);
            }
        }
        if (a10 == A.GO_TO_ARTIST_CONCERT && (collectionItemView instanceof Concert)) {
            commonHeaderCollectionItem2.setSubmenuItemSubTitle(((Concert) collectionItemView).getArtistName());
        }
        if (this.f41118e != null && collectionItemView.getUrl() == null && collectionItemView.getShortUrl() == null) {
            for (A a11 : this.f41118e) {
                if (a11 == a10) {
                    commonHeaderCollectionItem2.setEnabled(false);
                    return commonHeaderCollectionItem2;
                }
            }
        }
        return commonHeaderCollectionItem2;
    }

    @Override // Z6.c, Z6.f
    public CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView collectionItemView = this.f41115b;
        int contentType = collectionItemView.getContentType();
        boolean z10 = (contentType == 55 || contentType == 56 || contentType == 57 || contentType == 58) ? false : true;
        List<C> list = this.f41116c;
        Context context = this.f41114a;
        if (z10) {
            return i10 == 0 ? collectionItemView : a(context, list.get(i10 - 1), collectionItemView);
        }
        return a(context, list.get(i10), collectionItemView);
    }

    @Override // Z6.c, Z6.f
    public int getItemCount() {
        int contentType = this.f41115b.getContentType();
        boolean z10 = (contentType == 55 || contentType == 56 || contentType == 57 || contentType == 58) ? false : true;
        List<C> list = this.f41116c;
        return !z10 ? list.size() : list.size() + 1;
    }
}
