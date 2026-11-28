package org.bytedeco.javacpp.tools;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class UserClassLoader extends URLClassLoader {
    private List<String> paths;

    public UserClassLoader() {
        super(new URL[0]);
        this.paths = new ArrayList();
    }

    public void addPaths(String... strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            File file = new File(str);
            if (file.getName().equals("*")) {
                File[] fileArrListFiles = file.getParentFile().listFiles();
                String[] strArr2 = new String[fileArrListFiles.length];
                int i10 = 0;
                for (File file2 : fileArrListFiles) {
                    String path = file2.getPath();
                    if (path.endsWith(".jar") || path.endsWith(".JAR")) {
                        strArr2[i10] = path;
                        i10++;
                    }
                }
                addPaths((String[]) Arrays.copyOf(strArr2, i10));
            } else if (!this.paths.contains(str) && file.exists()) {
                this.paths.add(str);
                try {
                    addURL(file.toURI().toURL());
                } catch (MalformedURLException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        if (this.paths.isEmpty()) {
            addPaths(System.getProperty("user.dir"));
        }
        return super.findClass(str);
    }

    public String[] getPaths() {
        if (this.paths.isEmpty()) {
            addPaths(System.getProperty("user.dir"));
        }
        List<String> list = this.paths;
        return (String[]) list.toArray(new String[list.size()]);
    }

    public UserClassLoader(ClassLoader classLoader) {
        super(new URL[0], classLoader);
        this.paths = new ArrayList();
    }
}
