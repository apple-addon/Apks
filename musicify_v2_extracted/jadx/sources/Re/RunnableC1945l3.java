package Re;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;
import java.util.ArrayList;

/* JADX INFO: renamed from: Re.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1945l3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k4 f17978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4665p0 f17979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K2 f17980e;

    public RunnableC1945l3(K2 k10, String str, String str2, k4 k4Var, InterfaceC4665p0 interfaceC4665p0) {
        this.f17976a = str;
        this.f17977b = str2;
        this.f17978c = k4Var;
        this.f17979d = interfaceC4665p0;
        this.f17980e = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k4 k4Var = this.f17978c;
        String str = this.f17977b;
        String str2 = this.f17976a;
        InterfaceC4665p0 interfaceC4665p0 = this.f17979d;
        K2 k10 = this.f17980e;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            try {
                U u9 = k10.f17447d;
                if (u9 == null) {
                    k10.j().f17991f.c("Failed to get conditional properties; not connected to service", str2, str);
                    k10.e().I(interfaceC4665p0, arrayList);
                } else {
                    ArrayList<Bundle> arrayListC0 = o4.c0(u9.J3(str2, str, k4Var));
                    k10.A();
                    k10.e().I(interfaceC4665p0, arrayListC0);
                }
            } catch (RemoteException e10) {
                k10.j().f17991f.d("Failed to get conditional properties; remote exception", str2, str, e10);
                k10.e().I(interfaceC4665p0, arrayList);
            }
        } catch (Throwable th2) {
            k10.e().I(interfaceC4665p0, arrayList);
            throw th2;
        }
    }
}
