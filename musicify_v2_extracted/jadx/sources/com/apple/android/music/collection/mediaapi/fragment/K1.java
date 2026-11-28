package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.views.EmojiKeyboard;
import java.util.Objects;
import p338q8.AbstractC6140u3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K1 implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38769c;

    public /* synthetic */ K1(Object obj, int i10, Object obj2) {
        this.f38767a = i10;
        this.f38768b = obj;
        this.f38769c = obj2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        Object obj = this.f38769c;
        Object obj2 = this.f38768b;
        switch (this.f38767a) {
            case 0:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                p338q8.R1 r10 = (p338q8.R1) obj2;
                Objects.toString(r10.f70981b0.getQuery());
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                playlistFragment.B1().setPlaylistSearchTerm(r10.f70981b0.getQuery().toString());
                if (!z10) {
                    playlistFragment.dismissKeyboard();
                }
                break;
            default:
                if (z10) {
                    AbstractC6140u3 abstractC6140u3 = (AbstractC6140u3) obj;
                    ((EmojiKeyboard) obj2).e1(abstractC6140u3);
                    abstractC6140u3.f73605Y.clearFocus();
                }
                break;
        }
    }
}
