package com.apple.android.music.utils;

import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10940V;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.activity.BaseActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p301O7.C4403d;
import p301O7.C4406g;
import p394Sh.AbstractC6205a;
import p712ja.C19412Y;

/* JADX INFO: renamed from: com.apple.android.music.utils.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15577o extends AbstractC6205a<C4403d> {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActivityC9033t f52730b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4406g f52731c;

    public C15577o(ActivityC9033t activityC9033t, C4406g c4406g) {
        this.f52730b = activityC9033t;
        this.f52731c = c4406g;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        C15564i c15564i = C15564i.f52666a;
        C19412Y.f62180a.getClass();
        C19412Y.m25741j().m25683h(C19412Y.f62171G, Boolean.FALSE);
        m19465d();
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(Object obj) {
        final C4403d assetArtworkEvent = (C4403d) obj;
        C19981l.m26525g(assetArtworkEvent, "assetArtworkEvent");
        int i10 = assetArtworkEvent.f14972a;
        if (i10 == 2) {
            C15564i c15564i = C15564i.f52666a;
            int i11 = assetArtworkEvent.f14973b;
            boolean z10 = i11 > 0;
            ArrayList arrayList = new ArrayList();
            ActivityC9033t activityC9033t = this.f52730b;
            if (z10) {
                arrayList.add(new C11378b.d(activityC9033t.getString(R.string.later), new View.OnClickListener() { // from class: com.apple.android.music.utils.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f52714a.m19465d();
                    }
                }));
                String string = activityC9033t.getString(R.string.ok);
                final C4406g c4406g = this.f52731c;
                arrayList.add(new C11378b.d(string, new View.OnClickListener() { // from class: com.apple.android.music.utils.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C4403d c4403d = assetArtworkEvent;
                        if (c4403d.f14972a != 3) {
                            c4406g.m6734d(c4403d.f14974c);
                        }
                    }
                }));
            } else {
                arrayList.add(new C11378b.d(activityC9033t.getString(R.string.ok), new ViewOnClickListenerC10940V()));
                m19465d();
            }
            ((BaseActivity) activityC9033t).m15648n0(activityC9033t.getString(R.string.dialog_update_images_title), arrayList, z10 ? activityC9033t.getString(R.string.dialog_update_images_message, Integer.valueOf(i11)) : activityC9033t.getString(R.string.dialog_update_images_no_corrupted_images));
        }
        if (i10 == 4) {
            C15564i c15564i2 = C15564i.f52666a;
            C19412Y.f62180a.getClass();
            C19412Y.m25741j().m25683h(C19412Y.f62171G, Boolean.FALSE);
            m19465d();
        }
        if (i10 == 0) {
            m19465d();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m19465d() {
        dispose();
        if (C15564i.f52668c == this) {
            C15564i c15564i = C15564i.f52666a;
            C15564i.f52668c = null;
        }
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        C15564i c15564i = C15564i.f52666a;
        new C11497D0().m15767a();
        m19465d();
    }
}
