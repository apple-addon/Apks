package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.Executor;
import p563b5.C9788b;
import p563b5.C9793g;

/* JADX INFO: renamed from: androidx.profileinstaller.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9376b {

    /* JADX INFO: renamed from: a */
    public final Executor f33527a;

    /* JADX INFO: renamed from: b */
    public final C9377c.c f33528b;

    /* JADX INFO: renamed from: c */
    public final byte[] f33529c;

    /* JADX INFO: renamed from: d */
    public final File f33530d;

    /* JADX INFO: renamed from: e */
    public final String f33531e;

    /* JADX INFO: renamed from: f */
    public boolean f33532f = false;

    /* JADX INFO: renamed from: g */
    public C9788b[] f33533g;

    /* JADX INFO: renamed from: h */
    public byte[] f33534h;

    public C9376b(AssetManager assetManager, Executor executor, C9377c.c cVar, String str, File file) {
        this.f33527a = executor;
        this.f33528b = cVar;
        this.f33531e = str;
        this.f33530d = file;
        int i10 = Build.VERSION.SDK_INT;
        this.f33529c = i10 >= 31 ? C9793g.f35636a : i10 != 30 ? null : C9793g.f35637b;
    }

    /* JADX INFO: renamed from: a */
    public final FileInputStream m13276a(AssetManager assetManager, String str) throws IOException {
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

    /* JADX INFO: renamed from: b */
    public final void m13277b(final int i10, final Serializable serializable) {
        this.f33527a.execute(new Runnable() { // from class: b5.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f35620a.f33528b.mo13274a(i10, serializable);
            }
        });
    }
}
