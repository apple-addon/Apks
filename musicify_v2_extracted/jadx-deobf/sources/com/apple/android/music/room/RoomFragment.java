package com.apple.android.music.room;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.R;
import com.apple.android.music.common.C11491C0;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.model.UploadedVideo;
import com.apple.android.music.model.rooms.RoomResponse;
import com.apple.android.music.room.viewmodel.RoomViewModel;
import com.apple.android.music.utils.C15557f1;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p041Bj.C0433a;
import p524Z6.InterfaceC8239f;
import p694ic.C19138b;
import p829q8.C22245W2;
import p829q8.InterfaceC22696w0;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class RoomFragment extends BaseRoomFragment<RoomResponse> {

    /* JADX INFO: renamed from: j */
    public boolean f49977j = false;

    /* JADX INFO: renamed from: k */
    public C11491C0 f49978k;

    /* JADX INFO: renamed from: com.apple.android.music.room.RoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C14563a extends C22245W2 {
        public C14563a() {
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0041  */
        /* JADX WARN: Code duplicated, block: B:20:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0052  */
        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: d */
        public final void mo18848d(TextView textView, CollectionItemView collectionItemView, boolean z10) {
            int i10;
            long playbackDuration;
            String strM808d;
            if (!RoomFragment.this.f49930g.isFromCache) {
                super.mo18848d(textView, collectionItemView, z10);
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
                        strM808d = null;
                    } else {
                        strM808d = C0433a.m808d(i10, new StringBuilder());
                    }
                    if (strM808d == null) {
                        super.mo18848d(textView, collectionItemView, z10);
                    } else {
                        textView.setText(strM808d);
                    }
                }
                playbackDuration = ((Show) collectionItemView).getPlaybackDuration();
            }
            i10 = (int) playbackDuration;
            if (i10 == -1) {
                strM808d = null;
            } else {
                strM808d = C0433a.m808d(i10, new StringBuilder());
            }
            if (strM808d == null) {
                super.mo18848d(textView, collectionItemView, z10);
            } else {
                textView.setText(strM808d);
            }
        }

        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: f */
        public final InterfaceC11571R0 mo15248f(Context context, InterfaceC8239f interfaceC8239f) {
            RoomFragment roomFragment = RoomFragment.this;
            C11491C0 c11491c0 = roomFragment.f49978k;
            if (c11491c0 != null && c11491c0.f42887a == interfaceC8239f) {
                return c11491c0;
            }
            C11491C0 c11491c1 = new C11491C0(context, interfaceC8239f);
            roomFragment.f49978k = c11491c1;
            return c11491c1;
        }

        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: u */
        public final void mo17205u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
            if (C15557f1.m19406j(view.getContext())) {
                super.mo17205u(view, f10, (int) view.getContext().getResources().getDimension(R.dimen.endMargin), collectionItemView, i10);
            } else {
                super.mo17205u(view, f10, f11, collectionItemView, i10);
            }
        }

        @Override // p829q8.C22245W2
        /* JADX INFO: renamed from: z */
        public final int mo18849z() {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.RoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C14564b extends C14584n {
        @Override // com.apple.android.music.room.C14584n, com.apple.android.music.common.C12175x
        /* JADX INFO: renamed from: b */
        public final int mo5657b(int i10) {
            return i10 != 12 ? super.mo5657b(i10) : R.layout.grid_b_square;
        }
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: A1 */
    public final void mo18831A1(BaseResponse baseResponse) {
        if ("artist_see_all_page".equals(((RoomResponse) baseResponse).getComponentName())) {
            pushPlayActivityFeatureName("artist_see_all");
        } else {
            pushPlayActivityFeatureName(EditorialElement.Relationship.ROOM);
        }
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: r1 */
    public final void mo18832r1(Bundle bundle) {
        super.mo18832r1(bundle);
        this.f49977j = bundle.getBoolean("show_radio_provider", false);
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: s1 */
    public final InterfaceC22696w0 mo15238s1() {
        return new C14563a();
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: x1 */
    public final int mo18835x1() {
        int contentType = this.f49930g.getContentType();
        BaseRoomViewModel<T> baseRoomViewModel = this.f49930g;
        if (!baseRoomViewModel.isFromCache && (((contentType == 1 && baseRoomViewModel.isShouldShowAsTracklist()) || contentType == 42 || contentType == 9) && this.f49930g.isHomogeneous())) {
            return m18833t1();
        }
        return 1;
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: y1 */
    public final C12175x mo15241y1() {
        if (this.f49977j) {
            return new C14564b();
        }
        boolean zIsShouldShowAsTracklist = this.f49930g.isShouldShowAsTracklist();
        C14584n c14584n = new C14584n();
        c14584n.f50004d = 0;
        c14584n.f50005e = true;
        c14584n.f50003c = zIsShouldShowAsTracklist;
        return c14584n;
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: z1 */
    public final BaseRoomViewModel<RoomResponse> mo15242z1() {
        C19138b c19138b = new C19138b(this.metricsPageRenderEvent);
        C9167f0 store = getViewModelStore();
        AbstractC23015a defaultCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(store, c19138b, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(RoomViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h != null) {
            return (BaseRoomViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
