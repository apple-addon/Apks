package com.apple.android.music.collection2.fragment;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p262M9.C3671p;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11198h implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumPageFragment f40951a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f40952b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f40953c;

    public /* synthetic */ C11198h(AlbumPageFragment albumPageFragment, int i10, Context context) {
        this.f40951a = albumPageFragment;
        this.f40952b = i10;
        this.f40953c = context;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10 = AlbumPageFragment.f40849k;
        this.f40951a.getClass();
        int i11 = this.f40952b;
        Context context = this.f40953c;
        try {
            if (i11 == 1) {
                String string = context.getString(R.string.digital_master_kb_link);
                C19981l.m26524f(string, "getString(...)");
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
            } else {
                if (i11 != 2) {
                    if (i11 == 3) {
                        String string2 = context.getString(R.string.lossless_audio_kb_link);
                        C19981l.m26524f(string2, "getString(...)");
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string2)));
                    } else if (i11 == 4) {
                        C3671p.m5687d(context, R.id.settings_audio_quality, null, 6);
                    }
                    return Unit.f64582a;
                }
                String string3 = context.getString(R.string.lossless_audio_kb_link);
                C19981l.m26524f(string3, "getString(...)");
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string3)));
            }
        } catch (ActivityNotFoundException unused) {
        }
        return Unit.f64582a;
    }
}
