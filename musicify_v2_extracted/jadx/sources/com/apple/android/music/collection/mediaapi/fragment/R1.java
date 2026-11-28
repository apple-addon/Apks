package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p338q8.AbstractC6131tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$launchSearchFilterMode$1", f = "PlaylistFragment.kt", l = {BR.tilesPerRow, BR.topTitle, BR.trackProfileOwner, BR.upcomingTime}, m = "invokeSuspend")
public final class R1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f38991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f38992c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PlaylistFragment f38993a;

        public a(PlaylistFragment playlistFragment) {
            this.f38993a = playlistFragment;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
            PlaylistFragment playlistFragment = this.f38993a;
            p338q8.R1 r1A1 = playlistFragment.A1();
            if (r1A1 != null) {
                if (playlistFragment.f38945y) {
                    Object tag = r1A1.f70977X.getTag(R.id.original_height);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    if (num != null) {
                        playlistFragment.u1(num.intValue(), true);
                    }
                } else {
                    AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
                    if (abstractC6131tb == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    abstractC6131tb.f73570f0.getPaddingTop();
                }
                r1A1.f70978Y.performClick();
                playlistFragment.B1().getPlaylistSearchTerm();
                r1A1.f70981b0.s(playlistFragment.B1().getPlaylistSearchTerm(), false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R1(PlaylistFragment playlistFragment, Continuation<? super R1> continuation) {
        super(2, continuation);
        this.f38992c = playlistFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        R1 r10 = new R1(this.f38992c, continuation);
        r10.f38991b = obj;
        return r10;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((R1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:63:0x0106  */
    /* JADX WARN: Code duplicated, block: B:67:0x0112  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a7  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r12 == r0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0114, code lost:
    
        if (r11 == r0) goto L69;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.fragment.R1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
