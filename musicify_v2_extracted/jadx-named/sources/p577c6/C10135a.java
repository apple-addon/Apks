package p577c6;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import bi.C10083v;
import kotlin.coroutines.Continuation;
import p523Z5.C8214a;
import p523Z5.C8231r;
import p523Z5.C8233t;
import p523Z5.EnumC8219f;
import p688i6.C19106k;
import p775n6.C20758g;
import p939wk.C24758v;

/* JADX INFO: renamed from: c6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10135a implements InterfaceC10142h {

    /* JADX INFO: renamed from: a */
    public final Uri f37132a;

    /* JADX INFO: renamed from: b */
    public final C19106k f37133b;

    /* JADX INFO: renamed from: c6.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10142h.a<Uri> {
        @Override // p577c6.InterfaceC10142h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10142h mo14673a(Object obj, C19106k c19106k) {
            Uri uri = (Uri) obj;
            if (C20758g.m27352d(uri)) {
                return new C10135a(uri, c19106k);
            }
            return null;
        }
    }

    public C10135a(Uri uri, C19106k c19106k) {
        this.f37132a = uri;
        this.f37133b = c19106k;
    }

    @Override // p577c6.InterfaceC10142h
    /* JADX INFO: renamed from: a */
    public final Object mo14672a(Continuation<? super AbstractC10141g> continuation) {
        String strM14454j0 = C10083v.m14454j0(C10083v.m14440V(this.f37132a.getPathSegments(), 1), "/", null, null, null, 62);
        C19106k c19106k = this.f37133b;
        return new C10147m(new C8233t(C24758v.m30835b(C24758v.m30839f(c19106k.f61203a.getAssets().open(strM14454j0))), new C8231r(c19106k.f61203a), new C8214a()), C20758g.m27350b(MimeTypeMap.getSingleton(), strM14454j0), EnumC8219f.DISK);
    }
}
