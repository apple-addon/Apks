package com.apple.android.music.glidecomponents;

import java.io.InputStream;
import p306Oc.C4453j;
import p306Oc.C4465v;
import p306Oc.InterfaceC4461r;
import p306Oc.InterfaceC4462s;
import p327Pc.AbstractC4605a;
import p446V8.C7054d;

/* JADX INFO: renamed from: com.apple.android.music.glidecomponents.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12388a extends AbstractC4605a<C7054d> {

    /* JADX INFO: renamed from: com.apple.android.music.glidecomponents.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4462s<C7054d, InputStream> {
        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<C7054d, InputStream> mo6762c(C4465v c4465v) {
            return new C12388a(c4465v.m6792b(C4453j.class, InputStream.class));
        }
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(Object obj) {
        return true;
    }

    @Override // p327Pc.AbstractC4605a
    /* JADX INFO: renamed from: c */
    public final String mo6907c(Object obj) {
        ((C7054d) obj).getClass();
        return null;
    }
}
