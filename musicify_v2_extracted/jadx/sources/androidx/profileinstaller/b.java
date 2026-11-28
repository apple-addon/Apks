package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.Executor;
import p029b5.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f33026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.InterfaceC0396c f33027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f33028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f33029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33031f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p029b5.b[] f33032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f33033h;

    public b(AssetManager assetManager, Executor executor, c.InterfaceC0396c interfaceC0396c, String str, File file) {
        this.f33026a = executor;
        this.f33027b = interfaceC0396c;
        this.f33030e = str;
        this.f33029d = file;
        int i10 = Build.VERSION.SDK_INT;
        this.f33028c = i10 >= 31 ? g.f35090a : i10 != 30 ? null : g.f35091b;
    }

    public final FileInputStream a(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message == null) {
                return null;
            }
            message.contains("compressed");
            return null;
        }
    }

    public final void b(final int i10, final Serializable serializable) {
        this.f33026a.execute(new Runnable() { // from class: b5.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f35074a.f33027b.a(i10, serializable);
            }
        });
    }
}
