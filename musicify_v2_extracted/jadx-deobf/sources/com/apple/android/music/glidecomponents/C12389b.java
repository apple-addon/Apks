package com.apple.android.music.glidecomponents;

import java.io.InputStream;
import p306Oc.C4453j;
import p306Oc.C4465v;
import p306Oc.InterfaceC4461r;
import p306Oc.InterfaceC4462s;
import p327Pc.AbstractC4605a;
import p446V8.C7055e;

/* JADX INFO: renamed from: com.apple.android.music.glidecomponents.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12389b extends AbstractC4605a<C7055e> {

    /* JADX INFO: renamed from: com.apple.android.music.glidecomponents.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4462s<C7055e, InputStream> {
        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<C7055e, InputStream> mo6762c(C4465v c4465v) {
            return new C12389b(c4465v.m6792b(C4453j.class, InputStream.class));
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
        return ((C7055e) obj).f23823a;
    }
}
