package com.apple.android.music.room;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.common.C0;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.R0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.model.UploadedVideo;
import com.apple.android.music.model.rooms.RoomResponse;
import com.apple.android.music.room.viewmodel.RoomViewModel;
import com.apple.android.music.utils.f1;
import p338q8.InterfaceC6171w0;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class RoomFragment extends BaseRoomFragment<RoomResponse> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f48617j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0 f48618k;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends W2 {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0041  */
        /* JADX WARN: Code duplicated, block: B:20:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0052  */
        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void d(TextView textView, CollectionItemView collectionItemView, boolean z10) {
            int i10;
            long playbackDuration;
            String strD;
            if (!RoomFragment.this.f48570g.isFromCache) {
                super.d(textView, collectionItemView, z10);
                return;
            }
            int contentType = collectionItemView.getContentType();
            if (contentType == 14) {
                playbackDuration = ((UploadedVideo) collectionItemView).getPlaybackDuration();
            } else if (contentType == 30) {
                playbackDuration = ((Movie) collectionItemView).getPlaybackDuration();
            } else {
                if (contentType != 33) {
                    if (contentType == 27) {
                        playbackDuration = ((TvEpisode) collectionItemView).getPlaybackDuration();
                    } else {
                        i10 = -1;
                    }
                    if (i10 == -1) {
                        strD = null;
                    } else {
                        strD = Bj.a.d(i10, new StringBuilder());
                    }
                    if (strD == null) {
                        super.d(textView, collectionItemView, z10);
                    } else {
                        textView.setText(strD);
                    }
                }
                playbackDuration = ((Show) collectionItemView).getPlaybackDuration();
            }
            i10 = (int) playbackDuration;
            if (i10 == -1) {
                strD = null;
            } else {
                strD = Bj.a.d(i10, new StringBuilder());
            }
            if (strD == null) {
                super.d(textView, collectionItemView, z10);
            } else {
                textView.setText(strD);
            }
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final R0 f(Context context, Z6.f fVar) {
            RoomFragment roomFragment = RoomFragment.this;
            C0 c10 = roomFragment.f48618k;
            if (c10 != null && c10.f41694a == fVar) {
                return c10;
            }
            C0 c11 = new C0(context, fVar);
            roomFragment.f48618k = c11;
            return c11;
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
            if (f1.j(view.getContext())) {
                super.u(view, f10, (int) view.getContext().getResources().getDimension(R.dimen.endMargin), collectionItemView, i10);
            } else {
                super.u(view, f10, f11, collectionItemView, i10);
            }
        }

        @Override // p338q8.W2
        public final int z() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends n {
        @Override // com.apple.android.music.room.n, com.apple.android.music.common.C3568x
        public final int b(int i10) {
            return i10 != 12 ? super.b(i10) : R.layout.grid_b_square;
        }
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final void A1(BaseResponse baseResponse) {
        if ("artist_see_all_page".equals(((RoomResponse) baseResponse).getComponentName())) {
            pushPlayActivityFeatureName("artist_see_all");
        } else {
            pushPlayActivityFeatureName(EditorialElement.Relationship.ROOM);
        }
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final void r1(Bundle bundle) {
        super.r1(bundle);
        this.f48617j = bundle.getBoolean("show_radio_provider", false);
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final InterfaceC6171w0 s1() {
        return new a();
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final int x1() {
        int contentType = this.f48570g.getContentType();
        BaseRoomViewModel<T> baseRoomViewModel = this.f48570g;
        if (!baseRoomViewModel.isFromCache && (((contentType == 1 && baseRoomViewModel.isShouldShowAsTracklist()) || contentType == 42 || contentType == 9) && this.f48570g.isHomogeneous())) {
            return t1();
        }
        return 1;
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final C3568x y1() {
        if (this.f48617j) {
            return new b();
        }
        boolean zIsShouldShowAsTracklist = this.f48570g.isShouldShowAsTracklist();
        n nVar = new n();
        nVar.f48643d = 0;
        nVar.f48644e = true;
        nVar.f48642c = zIsShouldShowAsTracklist;
        return nVar;
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final BaseRoomViewModel<RoomResponse> z1() {
        p184ic.b bVar = new p184ic.b(this.metricsPageRenderEvent);
        f0 store = getViewModelStore();
        p374s3.a defaultCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar = new p413u3.d(store, bVar, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(RoomViewModel.class);
        String strH = dVarK.h();
        if (strH != null) {
            return (BaseRoomViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
