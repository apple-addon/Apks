package p064ci;

import Bd.c;
import G.b;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f37341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37342b;

    public g(int i10, Collection collection) {
        this.f37341a = collection;
        this.f37342b = i10;
    }

    private final Object readResolve() {
        return this.f37341a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) throws IOException {
        Object objD;
        l.g(input, "input");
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
            b bVar = new b(i11);
            while (i12 < i11) {
                bVar.add(input.readObject());
                i12++;
            }
            objD = c.d(bVar);
        } else {
            if (i10 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i10 + '.');
            }
            i iVar = new i(new c(i11));
            while (i12 < i11) {
                iVar.add(input.readObject());
                i12++;
            }
            objD = b.e(iVar);
        }
        this.f37341a = objD;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Collection] */
    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) throws IOException {
        l.g(output, "output");
        output.writeByte(this.f37342b);
        output.writeInt(this.f37341a.size());
        Iterator it = this.f37341a.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }

    public g() {
        this(0, x.f36258a);
    }
}
