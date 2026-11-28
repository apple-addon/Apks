package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.views.EmojiKeyboard;
import java.util.Objects;
import p829q8.AbstractC22159R1;
import p829q8.AbstractC22665u3;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.K1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC10832K1 implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39938a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39939b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f39940c;

    public /* synthetic */ ViewOnFocusChangeListenerC10832K1(Object obj, int i10, Object obj2) {
        this.f39938a = i10;
        this.f39939b = obj;
        this.f39940c = obj2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        Object obj = this.f39940c;
        Object obj2 = this.f39939b;
        switch (this.f39938a) {
            case 0:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                AbstractC22159R1 abstractC22159R1 = (AbstractC22159R1) obj2;
                Objects.toString(abstractC22159R1.f72689b0.getQuery());
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                playlistFragment.m15531B1().setPlaylistSearchTerm(abstractC22159R1.f72689b0.getQuery().toString());
                if (!z10) {
                    playlistFragment.dismissKeyboard();
                }
                break;
            default:
                if (z10) {
                    AbstractC22665u3 abstractC22665u3 = (AbstractC22665u3) obj;
                    ((EmojiKeyboard) obj2).m16127e1(abstractC22665u3);
                    abstractC22665u3.f75313Y.clearFocus();
                }
                break;
        }
    }
}
