package ee;

import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: renamed from: ee.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18287h implements InterfaceC18280a {

    /* JADX INFO: renamed from: a */
    public final Object f58773a;

    /* JADX INFO: renamed from: b */
    public final Object f58774b;

    public C18287h(C18290k c18290k, C18289j c18289j) {
        this.f58773a = c18289j;
        Objects.requireNonNull(c18290k);
        this.f58774b = c18290k;
    }

    @Override // ee.InterfaceC18280a
    /* JADX INFO: renamed from: b */
    public void mo1741b(Bitmap bitmap) {
        C18289j c18289j = (C18289j) this.f58773a;
        c18289j.f58783b = bitmap;
        C18290k c18290k = (C18290k) this.f58774b;
        c18290k.f58798n = c18289j;
        c18290k.m24302a();
    }

    public C18287h() {
        this.f58773a = new LinkedHashMap();
        this.f58774b = new LinkedHashMap();
    }
}
