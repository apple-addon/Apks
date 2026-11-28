package p808p1;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p195J3.C2462J;

/* JADX INFO: renamed from: p1.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21418V implements InterfaceC21448g1 {

    /* JADX INFO: renamed from: a */
    public final Context f69545a;

    public C21418V(Context context) {
        this.f69545a = context;
    }

    @Override // p808p1.InterfaceC21448g1
    /* JADX INFO: renamed from: a */
    public final void mo28158a(String str) {
        try {
            this.f69545a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e10) {
            throw new IllegalArgumentException(C2462J.m3878c('.', "Can't open ", str), e10);
        }
    }
}
