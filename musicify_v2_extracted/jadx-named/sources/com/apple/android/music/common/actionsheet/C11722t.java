package com.apple.android.music.common.actionsheet;

import android.content.Context;
import bi.C10075n;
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
import p041Bj.C0433a;
import p524Z6.C8236c;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11722t extends C8236c {

    /* JADX INFO: renamed from: a */
    public final Context f42306a;

    /* JADX INFO: renamed from: b */
    public final CollectionItemView f42307b;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC11611C> f42308c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC11611C> f42309d;

    /* JADX INFO: renamed from: e */
    public EnumC11600A[] f42310e;

    public C11722t(Context context, CollectionItemView collectionItemView, List<InterfaceC11611C> list, List<InterfaceC11611C> list2) {
        this.f42306a = context;
        this.f42307b = collectionItemView;
        this.f42308c = list;
        this.f42309d = list2;
    }

    /* JADX INFO: renamed from: a */
    public final CommonHeaderCollectionItem m15946a(Context context, InterfaceC11611C interfaceC11611C, CollectionItemView collectionItemView) {
        Ticket[] tickets;
        Ticket[] tickets2;
        int radioLikeState;
        if (!(interfaceC11611C instanceof EnumC11600A)) {
            if (!(interfaceC11611C instanceof C11612D)) {
                return null;
            }
            C11612D c11612d = (C11612D) interfaceC11611C;
            CollectionItemView collectionItemView2 = c11612d.f41962a;
            Ticket ticket = (!(collectionItemView2 instanceof Concert) || (tickets = ((Concert) collectionItemView2).getTickets()) == null) ? null : (Ticket) C10075n.m14363W(c11612d.f41963b, tickets);
            CommonHeaderCollectionItem commonHeaderCollectionItem = new CommonHeaderCollectionItem(ticket != null ? ticket.getVendor() : null, null);
            commonHeaderCollectionItem.setShowCheckmark(false);
            commonHeaderCollectionItem.setShowArrowUpForward(true);
            return commonHeaderCollectionItem;
        }
        EnumC11600A enumC11600A = (EnumC11600A) interfaceC11611C;
        int i10 = enumC11600A.titleResourceId;
        Context context2 = this.f42306a;
        String string = context2.getString(i10);
        if (enumC11600A == EnumC11600A.SLEEP_TIMER && SleepTimer.getInstance(AppleMusicApplication.f38470Q).isSleepTimerSet()) {
            SleepTimer.Companion companion = SleepTimer.INSTANCE;
            Long value = companion.getOnTickLiveData().getValue();
            if (value != null) {
                string = C0433a.m809e(context2, (int) (value.longValue() / 1000));
            } else {
                Pair<Integer, Integer> value2 = companion.getOnPlayerQueueLiveData().getValue();
                if (value2 != null) {
                    Integer second = value2.getSecond();
                    string = context2.getResources().getQuantityString(R.plurals.sleep_timer_turn_off_tracks, second.intValue(), second);
                }
            }
        }
        CommonHeaderCollectionItem commonHeaderCollectionItem2 = new CommonHeaderCollectionItem(string, context.getDrawable(enumC11600A.iconResourceId));
        commonHeaderCollectionItem2.setShowCheckmark((collectionItemView instanceof PlaybackItem) && (((radioLikeState = ((PlaybackItem) collectionItemView).getRadioLikeState()) == 1 && enumC11600A == EnumC11600A.PLAY_MORE_LIKE_THIS) || (radioLikeState == 2 && enumC11600A == EnumC11600A.PLAY_LESS_LIKE_THIS)));
        if (enumC11600A == EnumC11600A.GET_TICKETS_CONCERT_TITLE) {
            commonHeaderCollectionItem2.setSubmenuExpanded(true);
            commonHeaderCollectionItem2.setShowChevronIcon(true);
        }
        if (enumC11600A == EnumC11600A.GET_TICKETS_CONCERT && (collectionItemView instanceof Concert) && (tickets2 = ((Concert) collectionItemView).getTickets()) != null && tickets2.length != 0) {
            if (tickets2.length == 1) {
                commonHeaderCollectionItem2.setShowArrowUpForward(true);
                commonHeaderCollectionItem2.setSubmenuItemSubTitle(tickets2[0].getVendor());
            } else {
                commonHeaderCollectionItem2.setShowChevronIcon(true);
            }
        }
        if (enumC11600A == EnumC11600A.GO_TO_ARTIST_CONCERT && (collectionItemView instanceof Concert)) {
            commonHeaderCollectionItem2.setSubmenuItemSubTitle(((Concert) collectionItemView).getArtistName());
        }
        if (this.f42310e != null && collectionItemView.getUrl() == null && collectionItemView.getShortUrl() == null) {
            for (EnumC11600A enumC11600A2 : this.f42310e) {
                if (enumC11600A2 == enumC11600A) {
                    commonHeaderCollectionItem2.setEnabled(false);
                    return commonHeaderCollectionItem2;
                }
            }
        }
        return commonHeaderCollectionItem2;
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView collectionItemView = this.f42307b;
        int contentType = collectionItemView.getContentType();
        boolean z10 = (contentType == 55 || contentType == 56 || contentType == 57 || contentType == 58) ? false : true;
        List<InterfaceC11611C> list = this.f42308c;
        Context context = this.f42306a;
        if (z10) {
            return i10 == 0 ? collectionItemView : m15946a(context, list.get(i10 - 1), collectionItemView);
        }
        return m15946a(context, list.get(i10), collectionItemView);
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public int getItemCount() {
        int contentType = this.f42307b.getContentType();
        boolean z10 = (contentType == 55 || contentType == 56 || contentType == 57 || contentType == 58) ? false : true;
        List<InterfaceC11611C> list = this.f42308c;
        return !z10 ? list.size() : list.size() + 1;
    }
}
