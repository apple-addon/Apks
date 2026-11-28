package com.apple.android.music.utils;

import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.utils.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4165o extends Sh.a<O7.d> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityC2871t f51348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O7.g f51349c;

    public C4165o(ActivityC2871t activityC2871t, O7.g gVar) {
        this.f51348b = activityC2871t;
        this.f51349c = gVar;
    }

    @Override // p522zh.k
    public final void b() {
        C4153i c4153i = C4153i.f51285a;
        p202ja.Y.f60604a.getClass();
        p202ja.Y.j().h(p202ja.Y.f60595G, Boolean.FALSE);
        d();
    }

    @Override // p522zh.k
    public final void c(Object obj) {
        final O7.d assetArtworkEvent = (O7.d) obj;
        kotlin.jvm.internal.l.g(assetArtworkEvent, "assetArtworkEvent");
        int i10 = assetArtworkEvent.f14783a;
        if (i10 == 2) {
            C4153i c4153i = C4153i.f51285a;
            int i11 = assetArtworkEvent.f14784b;
            boolean z10 = i11 > 0;
            ArrayList arrayList = new ArrayList();
            ActivityC2871t activityC2871t = this.f51348b;
            if (z10) {
                arrayList.add(new C3368b.d(activityC2871t.getString(R.string.later), new View.OnClickListener() { // from class: com.apple.android.music.utils.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f51332a.d();
                    }
                }));
                String string = activityC2871t.getString(R.string.ok);
                final O7.g gVar = this.f51349c;
                arrayList.add(new C3368b.d(string, new View.OnClickListener() { // from class: com.apple.android.music.utils.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        O7.d dVar = assetArtworkEvent;
                        if (dVar.f14783a != 3) {
                            gVar.d(dVar.f14785c);
                        }
                    }
                }));
            } else {
                arrayList.add(new C3368b.d(activityC2871t.getString(R.string.ok), new com.apple.android.music.collection.mediaapi.fragment.V()));
                d();
            }
            ((BaseActivity) activityC2871t).n0(activityC2871t.getString(R.string.dialog_update_images_title), arrayList, z10 ? activityC2871t.getString(R.string.dialog_update_images_message, Integer.valueOf(i11)) : activityC2871t.getString(R.string.dialog_update_images_no_corrupted_images));
        }
        if (i10 == 4) {
            C4153i c4153i2 = C4153i.f51285a;
            p202ja.Y.f60604a.getClass();
            p202ja.Y.j().h(p202ja.Y.f60595G, Boolean.FALSE);
            d();
        }
        if (i10 == 0) {
            d();
        }
    }

    public final void d() {
        dispose();
        if (C4153i.f51287c == this) {
            C4153i c4153i = C4153i.f51285a;
            C4153i.f51287c = null;
        }
    }

    @Override // p522zh.k
    public final void onError(Throwable e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        C4153i c4153i = C4153i.f51285a;
        new com.apple.android.music.common.D0().a();
        d();
    }
}
