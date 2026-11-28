package com.apple.android.music.collection2.fragment;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.R;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlbumPageFragment f39771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f39773c;

    public /* synthetic */ h(AlbumPageFragment albumPageFragment, int i10, Context context) {
        this.f39771a = albumPageFragment;
        this.f39772b = i10;
        this.f39773c = context;
    }

    @Override // p308oi.a
    public final Object invoke() {
        int i10 = AlbumPageFragment.f39671k;
        this.f39771a.getClass();
        int i11 = this.f39772b;
        Context context = this.f39773c;
        try {
            if (i11 == 1) {
                String string = context.getString(R.string.digital_master_kb_link);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
            } else {
                if (i11 != 2) {
                    if (i11 == 3) {
                        String string2 = context.getString(R.string.lossless_audio_kb_link);
                        kotlin.jvm.internal.l.f(string2, "getString(...)");
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string2)));
                    } else if (i11 == 4) {
                        M9.p.d(context, R.id.settings_audio_quality, null, 6);
                    }
                    return Unit.f62964a;
                }
                String string3 = context.getString(R.string.lossless_audio_kb_link);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string3)));
            }
        } catch (ActivityNotFoundException unused) {
        }
        return Unit.f62964a;
    }
}
