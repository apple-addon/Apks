package com.apple.android.music.commerce.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.library2.C3659q;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.ui.modal.C4086a;
import com.apple.android.music.ui.modal.ContextMenuImageKt;
import kotlin.Unit;
import p263mc.AbstractC5499s;
import p456wa.B0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Z implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40208b;

    public /* synthetic */ Z(int i10, int i11, Object obj) {
        this.f40207a = i11;
        this.f40208b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        String string;
        Context context;
        Object obj3 = this.f40208b;
        switch (this.f40207a) {
            case 0:
                Throwable cause = (Throwable) obj;
                kotlin.jvm.internal.l.g(cause, "cause");
                kotlin.jvm.internal.l.g((Nj.G) obj2, "<unused var>");
                ((WelcomeUpsellFragment) obj3).showLoader(false, false);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int i10 = LibraryPinsFragment.f43875Q;
                ((LibraryPinsFragment) obj3).w1((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ContextMenuImageKt.a((com.apple.android.music.ui.modal.X) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                p423ue.a.b((N8.d) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((AbstractC5499s) obj3).f1((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                com.apple.android.music.replayinapp.a assetKind = (com.apple.android.music.replayinapp.a) obj;
                Bundle extras = (Bundle) obj2;
                kotlin.jvm.internal.l.g(assetKind, "assetKind");
                kotlin.jvm.internal.l.g(extras, "extras");
                String string2 = extras.getString("KEY_RELATIONSHIP_TITLE");
                int i11 = extras.getInt("KEY_SHELF_INDEX");
                int i12 = ReplayInAppFragment.f48404e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj3;
                B0 value = replayInAppFragment.t1().getSelectedTabStateFlow().getValue();
                replayInAppFragment.getViewController().f41698e = com.apple.android.music.metrics.c.e(i11, string2);
                int i13 = ReplayInAppFragment.a.C0563a.f48415a[assetKind.ordinal()];
                if (i13 == 1) {
                    Context context2 = replayInAppFragment.getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.replay_top_genres_page_id, String.valueOf(value != null ? Integer.valueOf(value.getYear()) : null));
                    } else {
                        string = null;
                    }
                } else if (i13 == 2) {
                    Context context3 = replayInAppFragment.getContext();
                    if (context3 != null) {
                        string = context3.getString(R.string.replay_artist_comparison_page_id, String.valueOf(value != null ? Integer.valueOf(value.getYear()) : null));
                    } else {
                        string = null;
                    }
                } else if (i13 == 3) {
                    Context context4 = replayInAppFragment.getContext();
                    if (context4 != null) {
                        string = context4.getString(R.string.replay_album_comparison_page_id, String.valueOf(value != null ? Integer.valueOf(value.getYear()) : null));
                    } else {
                        string = null;
                    }
                } else if (i13 == 4 && (context = replayInAppFragment.getContext()) != null) {
                    string = context.getString(R.string.replay_song_comparison_page_id, String.valueOf(value != null ? Integer.valueOf(value.getYear()) : null));
                } else {
                    string = null;
                }
                com.apple.android.music.metrics.b.L(replayInAppFragment.requireContext(), string);
                if (value == null) {
                    Context context5 = replayInAppFragment.getContext();
                    replayInAppFragment.showAlertDialog(new C4086a(context5 != null ? context5.getString(R.string.replay_asset_sharing_error_message) : null, null, new C3659q(replayInAppFragment, 6)));
                } else {
                    replayInAppFragment.u1(value, assetKind);
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ Z(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f40207a = i10;
        this.f40208b = componentCallbacksC2867o;
    }
}
