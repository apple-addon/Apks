package p939wk;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: wk.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24757u extends C24756t {
    /* JADX INFO: renamed from: k */
    public static Long m30833k(FileTime fileTime) {
        long millis = fileTime.toMillis();
        Long lValueOf = Long.valueOf(millis);
        if (millis != 0) {
            return lValueOf;
        }
        return null;
    }

    @Override // p939wk.C24756t, p939wk.AbstractC24748l
    /* JADX INFO: renamed from: f */
    public final C24747k mo10954f(C24762z path) {
        C24762z c24762zM30848a;
        C19981l.m26525g(path, "path");
        Path pathM30846p = path.m30846p();
        try {
            BasicFileAttributes attributes = Files.readAttributes(pathM30846p, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(pathM30846p) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            if (symbolicLink != null) {
                String str = C24762z.f84300b;
                c24762zM30848a = C24762z.a.m30848a(symbolicLink.toString());
            } else {
                c24762zM30848a = null;
            }
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lM30833k = fileTimeCreationTime != null ? m30833k(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lM30833k2 = fileTimeLastModifiedTime != null ? m30833k(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new C24747k(zIsRegularFile, zIsDirectory, c24762zM30848a, lValueOf, lM30833k, lM30833k2, fileTimeLastAccessTime != null ? m30833k(fileTimeLastAccessTime) : null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // p939wk.C24756t
    /* JADX INFO: renamed from: j */
    public final void mo30832j(C24762z source, C24762z target) throws IOException {
        C19981l.m26525g(source, "source");
        C19981l.m26525g(target, "target");
        try {
            Files.move(source.m30846p(), target.m30846p(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e10) {
            throw new FileNotFoundException(e10.getMessage());
        }
    }

    @Override // p939wk.C24756t
    public final String toString() {
        return "NioSystemFileSystem";
    }
}
