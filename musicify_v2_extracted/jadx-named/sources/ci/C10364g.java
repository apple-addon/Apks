package ci;

import bi.C10085x;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p129G.C1477b;

/* JADX INFO: renamed from: ci.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10364g implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public Object f37924a;

    /* JADX INFO: renamed from: b */
    public final int f37925b;

    public C10364g(int i10, Collection collection) {
        this.f37924a = collection;
        this.f37925b = i10;
    }

    private final Object readResolve() {
        return this.f37924a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) throws IOException {
        Object objM560d;
        C19981l.m26525g(input, "input");
        byte b10 = input.readByte();
        int i10 = b10 & 1;
        if ((b10 & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b10) + '.');
        }
        int i11 = input.readInt();
        if (i11 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i11 + '.');
        }
        int i12 = 0;
        if (i10 == 0) {
            C10359b c10359b = new C10359b(i11);
            while (i12 < i11) {
                c10359b.add(input.readObject());
                i12++;
            }
            objM560d = C0354c.m560d(c10359b);
        } else {
            if (i10 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i10 + '.');
            }
            C10366i c10366i = new C10366i(new C10360c(i11));
            while (i12 < i11) {
                c10366i.add(input.readObject());
                i12++;
            }
            objM560d = C1477b.m2531e(c10366i);
        }
        this.f37924a = objM560d;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Collection] */
    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) throws IOException {
        C19981l.m26525g(output, "output");
        output.writeByte(this.f37925b);
        output.writeInt(this.f37924a.size());
        Iterator it = this.f37924a.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }

    public C10364g() {
        this(0, C10085x.f36819a);
    }
}
