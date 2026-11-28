package p725k2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: k2.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19664x implements Iterable<Intent> {

    /* JADX INFO: renamed from: a */
    public final ArrayList<Intent> f63441a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public final Context f63442b;

    public C19664x(Context context) {
        this.f63442b = context;
    }

    /* JADX INFO: renamed from: d */
    public final void m26245d(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f63442b.getPackageManager());
        }
        if (component != null) {
            m26246e(component);
        }
        this.f63441a.add(intent);
    }

    /* JADX INFO: renamed from: e */
    public final void m26246e(ComponentName componentName) {
        Context context = this.f63442b;
        ArrayList<Intent> arrayList = this.f63441a;
        int size = arrayList.size();
        try {
            for (Intent intentM26216a = C19649i.m26216a(context, componentName); intentM26216a != null; intentM26216a = C19649i.m26216a(context, intentM26216a.getComponent())) {
                arrayList.add(size, intentM26216a);
            }
        } catch (PackageManager.NameNotFoundException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m26247f() {
        ArrayList<Intent> arrayList = this.f63441a;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.f63442b.startActivities(intentArr, null);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public final Iterator<Intent> iterator() {
        return this.f63441a.iterator();
    }
}
